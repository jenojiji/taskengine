package org.jeno.demo;

import org.jeno.core.RejectionPolicy;
import org.jeno.core.Task;
import org.jeno.core.TaskEngine;

public class V2ThreadPoolDemo {
    public static void main(String[] args) {
        TaskEngine engine = new TaskEngine(3, 10, RejectionPolicy.BLOCK,1000);
        for (int i = 1; i <= 10; i++) {
            int id = i;
            Task t = () -> {
                System.out.println("Task " + id + " started on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Task " + id + " finished on " + Thread.currentThread().getName());
            };
            engine.submit(t);
        }
        System.out.println("Main thread finished submitting tasks");

        // Let tasks run for a while then shutdown
        try {
            Thread.sleep(5000);
        } catch (InterruptedException ignored) {
        }

        System.out.println("Requesting shutdown...");
        engine.shutdown();
    }
}
