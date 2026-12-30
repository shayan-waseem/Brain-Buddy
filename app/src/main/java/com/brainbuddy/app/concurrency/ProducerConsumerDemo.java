package com.brainbuddy.app.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public class ProducerConsumerDemo {
    public interface Listener { void onEvent(String event); }

    private final BlockingQueue<String> queue = new LinkedBlockingQueue<>();
    private final AtomicBoolean running = new AtomicBoolean(true);
    private final List<Thread> threads = new ArrayList<>();

    public void start(Listener listener) {
        running.set(true);
        Thread producer = new Thread(() -> {
            int id = 1;
            while (running.get() && id <= 5) {
                String message = "Study reminder #" + id++;
                try {
                    queue.put(message);
                    listener.onEvent("Produced: " + message);
                    Thread.sleep(350);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "NotificationProducer");

        Thread consumer = new Thread(() -> {
            while (running.get()) {
                try {
                    String message = queue.take();
                    listener.onEvent("Consumed: " + message);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "NotificationConsumer");

        threads.add(producer);
        threads.add(consumer);
        producer.start();
        consumer.start();
    }

    public void stop() {
        running.set(false);
        for (Thread thread : threads) thread.interrupt();
        threads.clear();
        queue.clear();
    }
}
