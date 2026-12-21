package com.epam.textparser.parser;

import java.util.regex.Pattern;

import com.epam.textparser.entity.Paragraph;
import com.epam.textparser.entity.Text;

public class TextParser implements Parser<Text> {

    private static final Pattern PARAGRAPH_SEPARATOR = Pattern.compile("\\R+");

    private final Parser<Paragraph> paragraphParser;

    public TextParser() {
        this(new ParagraphParser());
    }

    public TextParser(Parser<Paragraph> paragraphParser) {
        this.paragraphParser = paragraphParser;
    }

    @Override
    public Text parse(String source) {
        Text text = new Text();
        for (String part : PARAGRAPH_SEPARATOR.split(source)) {
            if (!part.isBlank()) {
                text.add(paragraphParser.parse(part));
            }
        }
        return text;
    }
}
