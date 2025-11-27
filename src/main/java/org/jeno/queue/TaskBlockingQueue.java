package org.jeno.queue;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class TaskBlockingQueue<T> {
    private final T[] items;
    private int head = 0;
    private int tail = 0;
    private int count = 0;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();
    private final Condition notFull = lock.newCondition();

    @SuppressWarnings("unchecked")
    public TaskBlockingQueue(int capacity) {
        this.items = (T[]) new Object[capacity];
    }

    public void put(T element) throws InterruptedException {
        lock.lock();
        try {
            while (count == items.length) {
                notFull.await();
                System.out.println("producer waiting");
            }
            items[tail] = element;
            tail = (tail + 1) % items.length;
            count++;
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                notEmpty.await();
                System.out.println("consumer waiting");
            }
            T item = items[head];
            items[head] = null; // avoids memory leak
            head = (head + 1) % items.length;
            count--;

            notFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

    public boolean isEmpty() {
        return size() == 0;

    }
}
