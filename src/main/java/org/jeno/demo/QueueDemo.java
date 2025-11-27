package org.jeno.demo;

import org.jeno.queue.TaskBlockingQueue;

public class QueueDemo {
    public static void main(String[] args) {
        TaskBlockingQueue<Integer> queue = new TaskBlockingQueue<>(5);
        //Producer Thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println("Producer putting: " + i);
                    queue.put(i);
                    Thread.sleep(5000);

                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        //Consumer Thread
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    Integer item = queue.take();
                    System.out.println("Consumer took: " + item);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        producer.start();
        consumer.start();
    }
}
