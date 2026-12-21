package com.epam.textparser.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;

public class TextProcessingExceptionTest {

    @Test
    public void shouldKeepMessageAndCause() {
        Throwable cause = new RuntimeException("cause");
        TextProcessingException e = new TextProcessingException("message", cause);
        assertEquals("message", e.getMessage());
        assertSame(cause, e.getCause());
    }
}
