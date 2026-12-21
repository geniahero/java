package com.epam.textparser.entity;

public class Word extends TextComposite<Symbol> {

    public Word() {
        super("");
    }

    public String getValue() {
        return compose();
    }
}
