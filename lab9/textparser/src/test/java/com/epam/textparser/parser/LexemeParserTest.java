package com.epam.textparser.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.epam.textparser.entity.Lexeme;
import com.epam.textparser.entity.PunctuationMark;
import com.epam.textparser.entity.Word;

public class LexemeParserTest {

    private final LexemeParser parser = new LexemeParser();

    @Test
    public void shouldSplitWordAndPunctuation() {
        Lexeme lexeme = parser.parse("world,");
        assertEquals(2, lexeme.getComponents().size());
        assertTrue(lexeme.getComponents().get(0) instanceof Word);
        assertTrue(lexeme.getComponents().get(1) instanceof PunctuationMark);
        assertEquals("world,", lexeme.compose());
    }

    @Test
    public void shouldSplitBracketsAroundWord() {
        Lexeme lexeme = parser.parse("(hello)");
        assertEquals(3, lexeme.getComponents().size());
        assertTrue(lexeme.getComponents().get(0) instanceof PunctuationMark);
        assertEquals("hello", ((Word) lexeme.getComponents().get(1)).getValue());
    }

    @Test
    public void shouldKeepApostropheAndHyphenInsideWord() {
        assertEquals(1, parser.parse("don't").getComponents().size());
        assertEquals(1, parser.parse("well-known").getComponents().size());
        assertEquals(1, parser.parse("it’s").getComponents().size());
    }

    @Test
    public void shouldKeepSeveralPunctuationSymbolsTogether() {
        Lexeme lexeme = parser.parse("?!");
        assertEquals(1, lexeme.getComponents().size());
        assertEquals(2, ((PunctuationMark) lexeme.getComponents().get(0)).getComponents().size());
    }

    @Test
    public void shouldSplitIdentifiersByDots() {
        Lexeme lexeme = parser.parse("System.out");
        assertEquals(3, lexeme.getComponents().size());
        assertEquals("System.out", lexeme.compose());
    }

    @Test
    public void shouldKeepDigitsAndUnderscoreInWord() {
        Lexeme lexeme = parser.parse("var_1");
        assertEquals(1, lexeme.getComponents().size());
        assertEquals("var_1", ((Word) lexeme.getComponents().get(0)).getValue());
    }

    @Test
    public void shouldParseCyrillic() {
        Lexeme lexeme = parser.parse("класс.");
        assertEquals(2, lexeme.getComponents().size());
    }

    @Test
    public void shouldParseEmptyStringToEmptyLexeme() {
        assertTrue(parser.parse("").getComponents().isEmpty());
    }
}
