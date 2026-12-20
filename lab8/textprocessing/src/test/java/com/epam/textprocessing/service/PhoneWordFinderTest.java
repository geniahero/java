package com.epam.textprocessing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.Test;

import com.epam.textprocessing.entity.PhoneMatch;

public class PhoneWordFinderTest {

    private final PhoneWordFinder finder = new PhoneWordFinder();

    private void check(PhoneMatch expected, String phone, String... dictionary) {
        List<String> words = Arrays.asList(dictionary);
        assertEquals("String", Optional.ofNullable(expected), finder.findLongestWithString(phone, words));
        assertEquals("Stream", Optional.ofNullable(expected), finder.findLongestWithStream(phone, words));
    }

    @Test
    public void shouldFindWordInFormattedNumber() {
        check(new PhoneMatch("HELLO", 4), "+1 (800) 435-5626", "CALL", "JAVA", "HELLO", "WORLD");
    }

    @Test
    public void shouldFindWordCoveringWholeNumber() {
        check(new PhoneMatch("JAVA", 0), "5282", "JAVA");
    }

    @Test
    public void shouldPreferLongestWord() {
        check(new PhoneMatch("CAT", 1), "1228", "AT", "CAT");
        check(new PhoneMatch("CAT", 1), "1228", "CAT", "AT");
    }

    @Test
    public void shouldPreferLeftmostWordOfSameLength() {
        check(new PhoneMatch("CAT", 0), "228822", "TAB", "CAT");
        check(new PhoneMatch("CAT", 0), "228822", "CAT", "TAB");
    }

    @Test
    public void shouldPreferFirstDictionaryWordForSameCode() {
        check(new PhoneMatch("CALL", 0), "2255", "CALL", "BALL");
        check(new PhoneMatch("BALL", 0), "2255", "BALL", "CALL");
    }

    @Test
    public void shouldIgnoreCaseOfDictionaryWords() {
        check(new PhoneMatch("java", 0), "5282", "java");
    }

    @Test
    public void shouldSkipInvalidDictionaryWords() {
        check(new PhoneMatch("CAT", 0), "228", "C4T", "", "кот", "C T", null, "CAT");
    }

    @Test
    public void shouldReturnEmptyWhenNothingFound() {
        check(null, "000111", "CALL", "JAVA");
        check(null, "5282", "CALL");
        check(null, "no digits", "CALL");
        check(null, "", "CALL");
    }

    @Test
    public void shouldReturnEmptyForEmptyDictionary() {
        List<String> empty = Collections.emptyList();
        assertFalse(finder.findLongestWithString("5282", empty).isPresent());
        assertFalse(finder.findLongestWithStream("5282", empty).isPresent());
    }

    @Test(expected = IllegalArgumentException.class)
    public void stringWayShouldRejectNullPhone() {
        finder.findLongestWithString(null, Arrays.asList("CAT"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void stringWayShouldRejectNullDictionary() {
        finder.findLongestWithString("228", null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void streamWayShouldRejectNullPhone() {
        finder.findLongestWithStream(null, Arrays.asList("CAT"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void streamWayShouldRejectNullDictionary() {
        finder.findLongestWithStream("228", null);
    }
}
