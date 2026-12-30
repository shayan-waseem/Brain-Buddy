package com.brainbuddy.app;

import org.junit.Test;
import com.brainbuddy.app.utils.Result;
import static org.junit.Assert.*;

public class ResultTest {
    @Test public void successContainsData() {
        Result<String> result = Result.success("saved");
        assertTrue(result.isSuccess());
        assertEquals("saved", result.getData());
        assertNull(result.getError());
    }

    @Test public void errorDoesNotContainData() {
        Result<String> result = Result.error("Database unavailable");
        assertFalse(result.isSuccess());
        assertEquals("Database unavailable", result.getError());
        assertNull(result.getData());
    }

    @Test public void loadingStateIsNotSuccess() {
        Result<Object> result = Result.loading();
        assertTrue(result.isLoading());
        assertFalse(result.isSuccess());
    }
}
