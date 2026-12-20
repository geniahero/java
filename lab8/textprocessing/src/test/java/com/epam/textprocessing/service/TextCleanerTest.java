package com.epam.textprocessing.service;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TextCleanerTest {

    private final TextCleaner cleaner = new TextCleaner();

    private void check(String expected, String text, char start, char end) {
        assertEquals("String: " + text, expected, cleaner.removeBetweenWithString(text, start, end));
        assertEquals("Stream: " + text, expected, cleaner.removeBetweenWithStream(text, start, end));
    }

    @Test
    public void shouldRemoveTextInBrackets() {
        check("Hello  world", "Hello (secret) world", '(', ')');
    }

    @Test
    public void shouldRemoveSeveralFragments() {
        check("ace", "a*b*c*d*e", '*', '*');
        check("a   b", "a (1) (2) b", '(', ')');
    }

    @Test
    public void shouldRemoveEverythingWhenWholeTextIsFragment() {
        check("", "(a)(b)", '(', ')');
        check("", "(abc)", '(', ')');
    }

    @Test
    public void shouldWorkWithMultilineText() {
        check("xy", "x(a\nb)y", '(', ')');
    }

    @Test
    public void shouldEscapeSpecialRegexCharacters() {
        check("ac", "a[b]c", '[', ']');
        check("ac", "a.b.c", '.', '.');
        check("ac", "a^b^c", '^', '^');
        check("ac", "a\\b\\c", '\\', '\\');
        check("ac", "a$b$c", '$', '$');
    }

    @Test
    public void shouldLeaveTextWithoutPairUntouched() {
        check("no brackets", "no brackets", '(', ')');
        check("a(b c", "a(b c", '(', ')');
        check("a)b(c", "a)b(c", '(', ')');
    }

    @Test
    public void shouldNotSupportNesting() {
        check("b)", "((a)b)", '(', ')');
    }

    @Test
    public void shouldHandleEmptyText() {
        check("", "", '(', ')');
    }

    @Test(expected = IllegalArgumentException.class)
    public void stringWayShouldRejectNull() {
        cleaner.removeBetweenWithString(null, '(', ')');
    }

    @Test(expected = IllegalArgumentException.class)
    public void streamWayShouldRejectNull() {
        cleaner.removeBetweenWithStream(null, '(', ')');
    }
}
