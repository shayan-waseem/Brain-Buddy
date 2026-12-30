package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.concurrency.LockDemo;
import com.brainbuddy.app.concurrency.ProducerConsumerDemo;
import com.brainbuddy.app.concurrency.TaskQueue;
import com.brainbuddy.app.utils.Result;

public class LabActivity extends AppCompatActivity {
    private Thread countdownThread;
    private ProducerConsumerDemo producerConsumer;
    private LockDemo lockDemo;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final TaskQueue<String> events = new TaskQueue<>();

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab);
        producerConsumer = new ProducerConsumerDemo();
        lockDemo = new LockDemo();
        findViewById(R.id.lab_thread).setOnClickListener(v -> startCountdown());
        findViewById(R.id.lab_producer).setOnClickListener(v -> startProducerConsumer());
        findViewById(R.id.lab_lock_safe).setOnClickListener(v -> runSafeLocks());
        findViewById(R.id.lab_lock_timeout).setOnClickListener(v -> runTimeoutLocks());
        findViewById(R.id.lab_stop).setOnClickListener(v -> stopAll());
        findViewById(R.id.lab_output).setTag(0);
    }

    private void append(String event) {
        events.enqueue(event);
        handler.post(() -> {
            StringBuilder output = new StringBuilder();
            int limit = 12;
            java.util.ArrayList<String> snapshot = new java.util.ArrayList<>();
            while (!events.isEmpty() && snapshot.size() < limit) snapshot.add(0, events.dequeue());
            for (String item : snapshot) output.append(item).append("\n");
            ((TextView)findViewById(R.id.lab_output)).setText(output.toString());
        });
    }

    private void startCountdown() {
        stopCountdown();
        countdownThread = new Thread(() -> {
            for (int i = 5; i > 0 && !Thread.currentThread().isInterrupted(); i--) {
                int remaining = i;
                handler.post(() -> append("Countdown: " + remaining));
                try { Thread.sleep(700); } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    append("Countdown interrupted - worker stopped safely");
                    return;
                }
            }
            if (!Thread.currentThread().isInterrupted()) append("Countdown complete");
        }, "StudyCountdown");
        append("Countdown thread started");
        countdownThread.start();
    }

    private void startProducerConsumer() {
        producerConsumer.start(this::append);
    }

    private void runSafeLocks() {
        append("Generic Result: " + (Result.success("Matching complete").isSuccess() ? "success" : "error"));
        append("Safe lock order: Resource A, then Resource B");
        lockDemo.runSafe(this::append);
    }

    private void runTimeoutLocks() {
        append("Bounded timeout lock demonstration started");
        lockDemo.runDeadlockDemo(this::append);
    }

    private void stopAll() {
        stopCountdown();
        producerConsumer.stop();
        lockDemo.stop();
        append("All demonstrations stopped and interrupted");
    }

    private void stopCountdown() {
        if (countdownThread != null) countdownThread.interrupt();
    }

    @Override protected void onDestroy() {
        stopAll();
        super.onDestroy();
    }
}
