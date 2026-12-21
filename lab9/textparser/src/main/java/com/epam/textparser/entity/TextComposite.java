package com.epam.textparser.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public abstract class TextComposite<T extends TextComponent> implements TextComponent {

    private final String delimiter;
    private final List<T> components = new ArrayList<>();

    protected TextComposite(String delimiter) {
        this.delimiter = delimiter;
    }

    public void add(T component) {
        components.add(component);
    }

    public List<T> getComponents() {
        return Collections.unmodifiableList(components);
    }

    @Override
    public String compose() {
        return components.stream()
                .map(TextComponent::compose)
                .collect(Collectors.joining(delimiter));
    }

    @Override
    public String toString() {
        return compose();
    }
}
