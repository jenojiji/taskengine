package org.jeno.demo;

import org.jeno.core.RejectionPolicy;
import org.jeno.core.TaskEngine;
import org.jeno.metrics.TaskEngineStats;

public class StatsPrinterDemo {
    public static void main(String[] args) throws InterruptedException {
        TaskEngine taskEngine = new TaskEngine(4, 20, RejectionPolicy.BLOCK, 500);

        //producers
        Thread producer = new Thread(() -> {
            int i = 1;
            while (i <= 50) {
                final int taskId = i++;
                taskEngine.submit(() -> {
                    try {
                        Thread.sleep(200 + (taskId % 5) * 1000);
                        System.out.println("Executed task: " + taskId + " on " + Thread.currentThread().getName());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });

                try {
                    Thread.sleep(100); // produce at steady rate
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "producer-thread");

        producer.start();

        //stats printer
        Thread printer = new Thread(() -> {
            try {
                while (true) {
                    TaskEngineStats stats = taskEngine.getStats();
                    System.out.println(stats);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                //exit
            }
        }, "stats-printer-thread");
        printer.setDaemon(true);
        printer.start();


        //wait until producers finish
        producer.join();

        // allow some time to finish processing
        Thread.sleep(5000);

        System.out.println("Requesting shutdown...");
        taskEngine.shutdown();

        //wait a bit to let workers exit
        Thread.sleep(2000);
        System.out.println("Final stats: " + taskEngine.getStats());

    }
}
