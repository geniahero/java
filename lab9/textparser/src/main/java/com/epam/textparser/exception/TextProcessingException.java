package com.epam.textparser.exception;

public class TextProcessingException extends Exception {

    private static final long serialVersionUID = 1L;

    public TextProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
