package com.brainbuddy.app.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class LockDemo {
    public interface Listener { void onEvent(String event); }

    private final ReentrantLock resourceA = new ReentrantLock();
    private final ReentrantLock resourceB = new ReentrantLock();
    private ExecutorService executor;

    public void runSafe(Listener listener) {
        executor = Executors.newFixedThreadPool(2);
        executor.execute(() -> access("Worker 1", listener));
        executor.execute(() -> access("Worker 2", listener));
        executor.shutdown();
    }

    public void runDeadlockDemo(Listener listener) {
        executor = Executors.newFixedThreadPool(2);
        executor.execute(() -> reverseAccess("Worker 1", listener, false));
        executor.execute(() -> reverseAccess("Worker 2", listener, true));
        executor.shutdown();
    }

    private void access(String name, Listener listener) {
        try {
            if (resourceA.tryLock(500, TimeUnit.MILLISECONDS)) {
                listener.onEvent(name + " locked Resource A");
                Thread.sleep(100);
                if (resourceB.tryLock(500, TimeUnit.MILLISECONDS)) {
                    listener.onEvent(name + " locked Resource B");
                    listener.onEvent(name + " completed safely");
                    resourceB.unlock();
                } else {
                    listener.onEvent(name + " waited for Resource B");
                }
                resourceA.unlock();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            listener.onEvent(name + " interrupted and cleaned up");
        }
    }

    private void reverseAccess(String name, Listener listener, boolean reverse) {
        ReentrantLock first = reverse ? resourceB : resourceA;
        ReentrantLock second = reverse ? resourceA : resourceB;
        try {
            if (first.tryLock(300, TimeUnit.MILLISECONDS)) {
                listener.onEvent(name + " locked " + (reverse ? "B" : "A"));
                Thread.sleep(180);
                if (second.tryLock(300, TimeUnit.MILLISECONDS)) {
                    listener.onEvent(name + " completed");
                    second.unlock();
                } else {
                    listener.onEvent(name + " timed out - no permanent deadlock");
                }
                first.unlock();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            listener.onEvent(name + " interrupted");
        }
    }

    public void stop() {
        if (executor != null) {
            executor.shutdownNow();
            try { executor.awaitTermination(1, TimeUnit.SECONDS); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
