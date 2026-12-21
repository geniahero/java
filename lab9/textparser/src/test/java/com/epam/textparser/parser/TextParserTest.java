package com.epam.textparser.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.epam.textparser.entity.Text;

public class TextParserTest {

    private final TextParser parser = new TextParser();

    @Test
    public void shouldSplitParagraphsByLineBreaks() {
        Text text = parser.parse("\tFirst paragraph.\n\tSecond   paragraph. Two sentences.\r\n\r\n\tThird.");
        assertEquals(3, text.getComponents().size());
        assertEquals(2, text.getComponents().get(1).getComponents().size());
    }

    @Test
    public void composedTextShouldHaveSingleSpaces() {
        Text text = parser.parse("A  \t b.\nC     d");
        assertEquals("A b.\nC d", text.compose());
    }

    @Test
    public void shouldIgnoreBlankLines() {
        assertEquals(2, parser.parse("\n\nOne.\n   \nTwo.\n").getComponents().size());
    }

    @Test
    public void emptySourceShouldGiveEmptyText() {
        assertTrue(parser.parse("").getComponents().isEmpty());
        assertTrue(parser.parse("  \n ").getComponents().isEmpty());
    }
}
