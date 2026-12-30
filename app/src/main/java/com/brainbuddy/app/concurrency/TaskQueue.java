package com.brainbuddy.app.concurrency;

import java.util.ArrayDeque;
import java.util.Deque;

public class TaskQueue<T> {
    private final Deque<T> items = new ArrayDeque<>();

    public synchronized void enqueue(T item) {
        if (item == null) throw new IllegalArgumentException("Task cannot be null");
        items.addLast(item);
    }

    public synchronized T dequeue() {
        return items.pollFirst();
    }

    public synchronized T peek() {
        return items.peekFirst();
    }

    public synchronized boolean isEmpty() {
        return items.isEmpty();
    }

    public synchronized int size() {
        return items.size();
    }
}
