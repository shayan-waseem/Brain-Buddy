package com.brainbuddy.app;

import org.junit.Test;
import com.brainbuddy.app.concurrency.TaskQueue;
import static org.junit.Assert.*;

public class TaskQueueTest {
    @Test public void queueUsesFIFOOrder() {
        TaskQueue<String> queue = new TaskQueue<>();
        queue.enqueue("first");
        queue.enqueue("second");
        assertEquals("first", queue.peek());
        assertEquals("first", queue.dequeue());
        assertEquals("second", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsNullTask() {
        new TaskQueue<String>().enqueue(null);
    }
}
