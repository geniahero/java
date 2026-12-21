package com.epam.textparser.comparator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.Test;

import com.epam.textparser.entity.Symbol;
import com.epam.textparser.entity.Word;
import com.epam.textparser.util.LetterClassifier;

public class VowelWordComparatorTest {

    private final VowelWordComparator comparator = new VowelWordComparator(new LetterClassifier());

    private Word word(String value) {
        Word word = new Word();
        for (char c : value.toCharArray()) {
            word.add(new Symbol(c));
        }
        return word;
    }

    private String sort(String... values) {
        List<Word> words = Arrays.stream(values).map(this::word).collect(Collectors.toList());
        words.sort(comparator);
        return words.stream().map(Word::getValue).collect(Collectors.joining(" "));
    }

    @Test
    public void shouldSortByFirstConsonant() {
        assertEquals("egg an apple orange", sort("apple", "orange", "egg", "an"));
    }

    @Test
    public void wordsWithoutConsonantsShouldGoFirst() {
        assertEquals("a I egg", sort("egg", "I", "a"));
    }

    @Test
    public void shouldIgnoreCaseOfConsonant() {
        assertEquals("Egg an", sort("an", "Egg"));
        assertEquals("Egg an", sort("Egg", "an"));
    }

    @Test
    public void sameConsonantShouldBeSortedByWord() {
        assertEquals("an and ant", sort("and", "ant", "an"));
    }

    @Test
    public void sameWordsIgnoringCaseShouldBeEqual() {
        assertEquals(0, comparator.compare(word("ant"), word("Ant")));
    }

    @Test
    public void shouldSkipVowelsBeforeConsonant() {
        assertTrue(comparator.compare(word("oak"), word("ink")) < 0);
        assertEquals("o'clock", sort("o'clock"));
    }

    @Test
    public void shouldSortRussianWords() {
        String result = sort("яблоко", "урок", "эхо");
        assertEquals("яблоко урок эхо", result);
    }
}
