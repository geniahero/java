package com.epam.railway.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

public class RailwayExceptionTest {

    @Test
    public void shouldKeepMessage() {
        RailwayException e = new RailwayException("message");
        assertEquals("message", e.getMessage());
        assertNull(e.getCause());
    }

    @Test
    public void shouldKeepMessageAndCause() {
        Throwable cause = new RuntimeException("cause");
        RailwayException e = new RailwayException("message", cause);
        assertEquals("message", e.getMessage());
        assertSame(cause, e.getCause());
    }
}
