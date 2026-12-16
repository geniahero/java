package com.epam.wordcount.service;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

public class WordCountServiceTest {

    private static final String TEXT = "Java is Java. JAVA, java-lang and javascript; stream streams Stream!";

    private final WordCountService service = new WordCountService();

    @Test
    public void customCounterShouldCountWholeWordsIgnoringCase() {
        assertEquals(4, WordCountService.CUSTOM_COUNTER.count(TEXT, "java"));
        assertEquals(2, WordCountService.CUSTOM_COUNTER.count(TEXT, "stream"));
        assertEquals(0, WordCountService.CUSTOM_COUNTER.count(TEXT, "python"));
    }

    @Test
    public void standardCounterShouldCountWholeWordsIgnoringCase() {
        assertEquals(Integer.valueOf(4), WordCountService.STANDARD_COUNTER.apply(TEXT, "java"));
        assertEquals(Integer.valueOf(2), WordCountService.STANDARD_COUNTER.apply(TEXT, "stream"));
        assertEquals(Integer.valueOf(0), WordCountService.STANDARD_COUNTER.apply(TEXT, "python"));
    }

    @Test
    public void bothCountersShouldHandleCyrillic() {
        String text = "Слово за словом, слово к слову. СЛОВО!";
        assertEquals(3, WordCountService.CUSTOM_COUNTER.count(text, "слово"));
        assertEquals(Integer.valueOf(3), WordCountService.STANDARD_COUNTER.apply(text, "слово"));
    }

    @Test
    public void blankWordShouldGiveZero() {
        assertEquals(0, WordCountService.CUSTOM_COUNTER.count(TEXT, null));
        assertEquals(0, WordCountService.CUSTOM_COUNTER.count(TEXT, "  "));
        assertEquals(Integer.valueOf(0), WordCountService.STANDARD_COUNTER.apply(TEXT, null));
        assertEquals(Integer.valueOf(0), WordCountService.STANDARD_COUNTER.apply(TEXT, ""));
    }

    @Test
    public void emptyTextShouldGiveZero() {
        assertEquals(0, WordCountService.CUSTOM_COUNTER.count("", "java"));
        assertEquals(Integer.valueOf(0), WordCountService.STANDARD_COUNTER.apply("", "java"));
    }

    @Test
    public void shouldFormatResultWithCustomInterface() {
        List<String> words = Arrays.asList("java", "stream", "python");
        assertEquals("[java-4, stream-2, python-0]",
                service.formatWithCustom(TEXT, words, WordCountService.CUSTOM_COUNTER));
    }

    @Test
    public void shouldFormatResultWithStandardInterface() {
        List<String> words = Arrays.asList("java", "stream", "python");
        assertEquals("[java-4, stream-2, python-0]",
                service.formatWithStandard(TEXT, words, WordCountService.STANDARD_COUNTER));
    }

    @Test
    public void bothWaysShouldGiveSameResult() {
        List<String> words = Arrays.asList("java", "is", "and", "lang", "missing");
        assertEquals(service.formatWithCustom(TEXT, words, WordCountService.CUSTOM_COUNTER),
                service.formatWithStandard(TEXT, words, WordCountService.STANDARD_COUNTER));
    }

    @Test
    public void shouldAcceptOwnLambdas() {
        List<String> words = Arrays.asList("a", "b");
        assertEquals("[a-1, b-1]", service.formatWithCustom("x", words, (text, word) -> 1));
        assertEquals("[a-2, b-2]", service.formatWithStandard("x", words, (text, word) -> 2));
    }

    @Test
    public void emptyWordsListShouldGiveEmptyBrackets() {
        assertEquals("[]", service.formatWithCustom(TEXT, Collections.<String>emptyList(),
                WordCountService.CUSTOM_COUNTER));
        assertEquals("[]", service.formatWithStandard(TEXT, Collections.<String>emptyList(),
                WordCountService.STANDARD_COUNTER));
    }
}
