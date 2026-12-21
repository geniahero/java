package com.epam.textparser.parser;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.epam.textparser.entity.Paragraph;

public class ParagraphParserTest {

    private final ParagraphParser parser = new ParagraphParser();

    @Test
    public void shouldSplitBySentenceEnds() {
        Paragraph paragraph = parser.parse("One two. Three four!  Five?");
        assertEquals(3, paragraph.getComponents().size());
        assertEquals("One two. Three four! Five?", paragraph.compose());
    }

    @Test
    public void shouldSplitAfterEllipsis() {
        assertEquals(2, parser.parse("Wait... Really?").getComponents().size());
        assertEquals(2, parser.parse("Wait… Really?").getComponents().size());
    }

    @Test
    public void shouldSplitAfterClosingQuoteOrBracket() {
        assertEquals(2, parser.parse("He said \"hi.\" Then left.").getComponents().size());
        assertEquals(2, parser.parse("It works (really!) Next one.").getComponents().size());
    }

    @Test
    public void shouldNotSplitInsideIdentifiers() {
        assertEquals(1, parser.parse("System.out.println works well.").getComponents().size());
    }

    @Test
    public void shouldTrimLeadingTab() {
        Paragraph paragraph = parser.parse("\t\tFirst one.\tSecond one.");
        assertEquals(2, paragraph.getComponents().size());
        assertEquals("First one. Second one.", paragraph.compose());
    }

    @Test
    public void shouldKeepTextWithoutTerminatorAsOneSentence() {
        assertEquals(1, parser.parse("no end here").getComponents().size());
    }
}
