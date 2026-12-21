package com.epam.textparser.parser;

import java.util.regex.Pattern;

import com.epam.textparser.entity.Paragraph;
import com.epam.textparser.entity.Sentence;

public class ParagraphParser implements Parser<Paragraph> {

    private static final Pattern SENTENCE_SEPARATOR =
            Pattern.compile("(?<=[.!?…][\"'»”)\\]]{0,2})\\s+", Pattern.UNICODE_CHARACTER_CLASS);

    private final Parser<Sentence> sentenceParser;

    public ParagraphParser() {
        this(new SentenceParser());
    }

    public ParagraphParser(Parser<Sentence> sentenceParser) {
        this.sentenceParser = sentenceParser;
    }

    @Override
    public Paragraph parse(String source) {
        Paragraph paragraph = new Paragraph();
        for (String part : SENTENCE_SEPARATOR.split(source.trim())) {
            if (!part.isBlank()) {
                paragraph.add(sentenceParser.parse(part));
            }
        }
        return paragraph;
    }
}
