package com.epam.textparser.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Collections;
import java.util.List;

import org.junit.Test;

import com.epam.textparser.entity.Text;
import com.epam.textparser.entity.Word;
import com.epam.textparser.parser.TextParser;

public class WordServiceTest {

    private final WordService service = new WordService();
    private final TextParser parser = new TextParser();

    @Test
    public void shouldExtractAllWordsInOrder() {
        Text text = parser.parse("Hello, world!\n\tOne (two).");
        assertEquals("Hello world One two", service.format(service.extractWords(text)));
    }

    @Test
    public void shouldSortVowelWordsByFirstConsonant() {
        Text text = parser.parse("Apple and orange.\n\tEgg  is   an item!");
        List<Word> words = service.sortVowelWords(text);
        assertEquals("Egg an and Apple orange is item", service.format(words));
    }

    @Test
    public void shouldIgnoreWordsStartingWithConsonantDigitOrUnderscore() {
        Text text = parser.parse("book 2nd _under cat");
        assertTrue(service.sortVowelWords(text).isEmpty());
    }

    @Test
    public void shouldKeepDuplicates() {
        Text text = parser.parse("is is an");
        assertEquals("an is is", service.format(service.sortVowelWords(text)));
    }

    @Test
    public void shouldHandleRussianText() {
        Text text = parser.parse("Инкапсуляция является экземпляром.");
        assertEquals("является экземпляром Инкапсуляция",
                service.format(service.sortVowelWords(text)));
    }

    @Test
    public void emptyWordShouldNotCountAsVowelWord() {
        Text text = parser.parse("");
        assertTrue(service.sortVowelWords(text).isEmpty());
        assertEquals("", service.format(Collections.<Word>emptyList()));
    }

    @Test
    public void shouldNotFailOnEmptyWord() {
        // слово без символов не должно попадать в результат
        Text text = new Text();
        com.epam.textparser.entity.Paragraph paragraph = new com.epam.textparser.entity.Paragraph();
        com.epam.textparser.entity.Sentence sentence = new com.epam.textparser.entity.Sentence();
        com.epam.textparser.entity.Lexeme lexeme = new com.epam.textparser.entity.Lexeme();
        lexeme.add(new Word());
        sentence.add(lexeme);
        paragraph.add(sentence);
        text.add(paragraph);
        assertTrue(service.sortVowelWords(text).isEmpty());
    }
}
