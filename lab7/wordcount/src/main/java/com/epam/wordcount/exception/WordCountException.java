package com.epam.wordcount.exception;

public class WordCountException extends Exception {

    private static final long serialVersionUID = 1L;

    public WordCountException(String message, Throwable cause) {
        super(message, cause);
    }
}
