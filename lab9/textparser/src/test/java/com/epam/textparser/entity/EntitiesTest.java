package com.epam.textparser.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class EntitiesTest {

    private Word word(String value) {
        Word word = new Word();
        for (char c : value.toCharArray()) {
            word.add(new Symbol(c));
        }
        return word;
    }

    @Test
    public void symbolShouldKeepValue() {
        Symbol symbol = new Symbol('a');
        assertEquals('a', symbol.getValue());
        assertEquals("a", symbol.compose());
        assertEquals("a", symbol.toString());
    }

    @Test
    public void wordShouldJoinSymbolsWithoutDelimiter() {
        Word word = word("Java");
        assertEquals("Java", word.getValue());
        assertEquals("Java", word.toString());
        assertEquals(4, word.getComponents().size());
    }

    @Test
    public void lexemeShouldJoinPartsWithoutDelimiter() {
        PunctuationMark mark = new PunctuationMark();
        mark.add(new Symbol(','));
        Lexeme lexeme = new Lexeme();
        lexeme.add(word("hi"));
        lexeme.add(mark);
        assertEquals("hi,", lexeme.compose());
    }

    @Test
    public void sentenceAndParagraphShouldUseSingleSpace() {
        Lexeme first = new Lexeme();
        first.add(word("a"));
        Lexeme second = new Lexeme();
        second.add(word("b"));
        Sentence sentence = new Sentence();
        sentence.add(first);
        sentence.add(second);
        assertEquals("a b", sentence.compose());

        Paragraph paragraph = new Paragraph();
        paragraph.add(sentence);
        paragraph.add(sentence);
        assertEquals("a b a b", paragraph.compose());
    }

    @Test
    public void textShouldSeparateParagraphsWithNewLine() {
        Lexeme lexeme = new Lexeme();
        lexeme.add(word("a"));
        Sentence sentence = new Sentence();
        sentence.add(lexeme);
        Paragraph paragraph = new Paragraph();
        paragraph.add(sentence);
        Text text = new Text();
        text.add(paragraph);
        text.add(paragraph);
        assertEquals("a\na", text.compose());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void componentsShouldBeUnmodifiable() {
        word("a").getComponents().clear();
    }

    @Test
    public void emptyCompositeShouldComposeToEmptyString() {
        assertTrue(new Text().compose().isEmpty());
    }
}
