package org.jeno.demo;

import org.jeno.core.Task;

public class BasicDemo {
    public static void main(String[] args) {
        System.out.println("BasicDemo started");
        Task task = () -> System.out.println("Hello from task in thread:" + Thread.currentThread().getName());
        task.execute();
    }
}
