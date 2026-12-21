package com.epam.textparser.util;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class LetterClassifierTest {

    private final LetterClassifier classifier = new LetterClassifier();

    @Test
    public void shouldRecognizeEnglishVowels() {
        for (char c : "aeiouAEIOU".toCharArray()) {
            assertTrue(String.valueOf(c), classifier.isVowel(c));
            assertFalse(String.valueOf(c), classifier.isConsonant(c));
        }
    }

    @Test
    public void shouldRecognizeRussianVowels() {
        for (char c : "аеёиоуыэюяАЯ".toCharArray()) {
            assertTrue(String.valueOf(c), classifier.isVowel(c));
        }
    }

    @Test
    public void shouldRecognizeConsonants() {
        assertTrue(classifier.isConsonant('b'));
        assertTrue(classifier.isConsonant('Y'));
        assertTrue(classifier.isConsonant('б'));
        assertFalse(classifier.isVowel('b'));
    }

    @Test
    public void nonLettersShouldBeNeitherVowelNorConsonant() {
        for (char c : "5_'-. ".toCharArray()) {
            assertFalse(classifier.isVowel(c));
            assertFalse(classifier.isConsonant(c));
        }
    }
}
