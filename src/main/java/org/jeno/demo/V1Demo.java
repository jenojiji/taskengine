//package org.jeno.demo;
//
//import org.jeno.core.TaskEngine;
//
//public class V1Demo {
//    public static void main(String[] args) {
//        TaskEngine taskEngine = new TaskEngine();
//        for (int i = 1; i <= 5; i++) {
//            int id=i;
//            taskEngine.submit(()->{
//                System.out.println("Task " + id + " running on: " + Thread.currentThread().getName());
//                try {
//                    Thread.sleep(1000);
//                } catch (Exception ignored) {}
//            });
//        }
//        System.out.println("Main thread done");
//    }
//}
