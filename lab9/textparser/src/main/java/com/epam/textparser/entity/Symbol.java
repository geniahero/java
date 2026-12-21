package com.epam.textparser.entity;

public class Symbol implements TextComponent {

    private final char value;

    public Symbol(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    @Override
    public String compose() {
        return String.valueOf(value);
    }

    @Override
    public String toString() {
        return compose();
    }
}
