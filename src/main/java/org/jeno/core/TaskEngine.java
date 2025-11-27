package org.jeno.core;

public class TaskEngine {
    public void submit(Task task) {
        Thread worker=new Thread(()->{
            try{
                task.execute();
            }catch(Exception e){
                e.printStackTrace();
            }
        });
        worker.start();

    }
}
