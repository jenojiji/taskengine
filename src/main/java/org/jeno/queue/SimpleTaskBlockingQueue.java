package org.jeno.queue;

public class SimpleTaskBlockingQueue<T> {
    private final T[] items;
    private int head = 0;
    private int tail = 0;
    private int count = 0;

    @SuppressWarnings("unchecked")
    public SimpleTaskBlockingQueue(int capacity) {
        this.items = (T[]) new Object[capacity];
    }

    //put an element into the queue (block if full)
    public synchronized void put(T element) throws InterruptedException {
        while (count == items.length) {
            wait();
        }
        items[tail] = element;
        tail = (tail + 1) % items.length;
        count++;

        notify(); //wake a waiting consumer
    }

    //Take an element from queue (blocks if empty)
    public synchronized T take() throws InterruptedException {
        while (count == 0) {
            wait(); //release lock and waits
        }

        T item = items[head];
        items[head] = null;
        head = (head + 1) % items.length;
        count--;

        notify(); //wake a waiting producer
        return item;
    }

    public synchronized int size() {
        return count;
    }

    public synchronized boolean isEmpty() {
        return count == 0;
    }
}
