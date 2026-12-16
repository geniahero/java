package com.epam.wordcount.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;

public class WordCountExceptionTest {

    @Test
    public void shouldKeepMessageAndCause() {
        Throwable cause = new RuntimeException("cause");
        WordCountException e = new WordCountException("message", cause);
        assertEquals("message", e.getMessage());
        assertSame(cause, e.getCause());
    }
}
