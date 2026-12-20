package com.epam.textprocessing.keypad;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PhoneKeypadTest {

    private final PhoneKeypad keypad = new PhoneKeypad();

    @Test
    public void shouldEncodeAllLetters() {
        assertEquals("22233344455566677778889999", keypad.encode("ABCDEFGHIJKLMNOPQRSTUVWXYZ"));
    }

    @Test
    public void shouldIgnoreCase() {
        assertEquals("5282", keypad.encode("Java"));
        assertEquals("5282", keypad.encode("java"));
    }

    @Test
    public void shouldEncodeEmptyWordToEmptyString() {
        assertEquals("", keypad.encode(""));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectDigits() {
        keypad.encode("C4T");
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonEnglishLetters() {
        keypad.encode("кот");
    }
}
