package com.epam.textparser.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.epam.textparser.entity.Sentence;

public class SentenceParserTest {

    private final SentenceParser parser = new SentenceParser();

    @Test
    public void shouldReplaceTabsAndSpaceSequencesWithSingleSpace() {
        Sentence sentence = parser.parse("  one \t\t two    three   four  ");
        assertEquals(4, sentence.getComponents().size());
        assertEquals("one two three four", sentence.compose());
    }

    @Test
    public void shouldKeepPunctuationInLexemes() {
        assertEquals("Hello, world!", parser.parse("Hello,   world!").compose());
    }

    @Test
    public void blankSourceShouldGiveEmptySentence() {
        assertTrue(parser.parse("   \t ").getComponents().isEmpty());
        assertTrue(parser.parse("").getComponents().isEmpty());
    }
}
