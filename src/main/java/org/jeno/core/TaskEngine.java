package org.jeno.core;

import org.jeno.metrics.TaskEngineStats;
import org.jeno.queue.SimpleTaskBlockingQueue;
import org.jeno.queue.TaskBlockingQueue;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TaskEngine {

    private final SimpleTaskBlockingQueue<Task> queue;
    private final Thread[] workers;
    public volatile boolean isShutdown = false;

    //Metrics
    private final AtomicLong totalSubmitted = new AtomicLong(0);
    private final AtomicLong totalCompleted = new AtomicLong(0);
    private final AtomicLong totalFailed = new AtomicLong(0);
    private final AtomicLong totalExecutionTimeNanos = new AtomicLong(0);
    private final AtomicInteger activeWorkers = new AtomicInteger(0);


    public TaskEngine(int workerCount, int queueCapacity) {
        this.queue = new SimpleTaskBlockingQueue<>(queueCapacity);
        this.workers = new Thread[workerCount];

        for (int i = 0; i < workerCount; i++) {
            int id = i;
            Thread worker = new Thread(() -> workerLoop(), "task-worker-" + id);
            workers[i] = worker;
            worker.start();
        }
    }

    private void workerLoop() {
        while (true) {
            try {
                if (isShutdown && queue.isEmpty()) {
                    break;
                }

                Task task = queue.take();

                //mark active
                activeWorkers.incrementAndGet();
                long start = System.nanoTime();

                try {
                    task.execute();
                    totalCompleted.incrementAndGet();
                } catch (Exception e) {
                    totalFailed.incrementAndGet();
                    System.err.println("Task execution failed in " +
                            Thread.currentThread().getName());
                    e.printStackTrace();
                } finally {
                    long elapsed = System.nanoTime() - start;
                    totalExecutionTimeNanos.addAndGet(elapsed);
                    activeWorkers.decrementAndGet();
                }
            } catch (InterruptedException e) {
                if (isShutdown) {
                    break;
                }
            }
        }
        System.out.println("Worker exiting: " + Thread.currentThread().getName());
    }


    public void submit(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("task cannot be null");
        }
        if (isShutdown) {
            throw new IllegalStateException("TaskEngine is shut down, cannot accept new tasks");
        }

        totalSubmitted.incrementAndGet();
        try {
            queue.put(task);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while submitting task", e);
        }

    }

    public void shutdown() {
        isShutdown = true;
        for (Thread worker : workers) {
            worker.interrupt();
        }
    }

    // Snapshot of current metrics
    public TaskEngineStats getStats() {
        return new TaskEngineStats(
                totalSubmitted.get(),
                totalCompleted.get(),
                totalFailed.get(),
                totalExecutionTimeNanos.get(),
                activeWorkers.get(),
                queue.size(),
                workers.length
        );
    }
}
