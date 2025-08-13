package com.jefferson;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue<T> {

    private final int maxSize;
    private final Queue<T> queue = new LinkedList<>();

    public BlockingQueue(int maxSize) {
        this.maxSize = maxSize;
    }

    public int getMaxSize() {
        return maxSize;
    }

    public synchronized int getCurrentSize() {
        return queue.size();
    }

    public synchronized void enqueue(T element) throws InterruptedException {
        while(queue.size() >= maxSize) {
            wait();
        }
        queue.offer(element);
        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while(queue.isEmpty()) {
            wait();
        }
        T element = queue.poll();
        notifyAll();
        return element;
    }
}
