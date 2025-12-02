package org.jeno.core;

import org.jeno.queue.TaskBlockingQueue;

public class TaskEngine {

    private final TaskBlockingQueue<Task> queue;
    private final Thread[] workers;
    public volatile boolean isShutdown = false;

    public TaskEngine(int workerCount, int queueCapacity) {
        this.queue = new TaskBlockingQueue<>(queueCapacity);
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

                try {
                    task.execute();
                } catch (Exception e) {
                    System.err.println("Task execution failed in " +
                            Thread.currentThread().getName());
                    e.printStackTrace();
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
}
