package com.epam.textprocessing.entity;

import java.util.Objects;

/**
 * Слово из словаря, найденное в телефонном номере.
 */
public class PhoneMatch {

    private final String word;
    private final int index;   // позиция в номере, состоящем только из цифр

    public PhoneMatch(String word, int index) {
        this.word = word;
        this.index = index;
    }

    public String getWord() {
        return word;
    }

    public int getIndex() {
        return index;
    }

    public int getLength() {
        return word.length();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PhoneMatch that = (PhoneMatch) o;
        return index == that.index && word.equals(that.word);
    }

    @Override
    public int hashCode() {
        return Objects.hash(word, index);
    }

    @Override
    public String toString() {
        return "PhoneMatch{word='" + word + "', index=" + index + '}';
    }
}
