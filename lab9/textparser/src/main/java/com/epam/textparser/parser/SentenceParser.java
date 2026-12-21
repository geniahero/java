package com.epam.textparser.parser;

import java.util.regex.Pattern;

import com.epam.textparser.entity.Lexeme;
import com.epam.textparser.entity.Sentence;

/**
 * Делит предложение на лексемы по пробелам и табуляциям. Любая последовательность
 * пробельных символов считается одним разделителем, поэтому при сборке текста
 * между лексемами остается ровно один пробел.
 */
public class SentenceParser implements Parser<Sentence> {

    private static final Pattern WHITESPACE = Pattern.compile("\\s+", Pattern.UNICODE_CHARACTER_CLASS);

    private final Parser<Lexeme> lexemeParser;

    public SentenceParser() {
        this(new LexemeParser());
    }

    public SentenceParser(Parser<Lexeme> lexemeParser) {
        this.lexemeParser = lexemeParser;
    }

    @Override
    public Sentence parse(String source) {
        Sentence sentence = new Sentence();
        for (String part : WHITESPACE.split(source)) {
            if (!part.isEmpty()) {
                sentence.add(lexemeParser.parse(part));
            }
        }
        return sentence;
    }
}
