package com.epam.textparser.parser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.epam.textparser.entity.Lexeme;
import com.epam.textparser.entity.PunctuationMark;
import com.epam.textparser.entity.Symbol;
import com.epam.textparser.entity.TextComposite;
import com.epam.textparser.entity.Word;

/**
 * Делит лексему на слова и знаки препинания, а те - на символы.
 * Слово: буквы, цифры, "_", внутри допускаются апостроф и дефис (don't, well-known).
 */
public class LexemeParser implements Parser<Lexeme> {

    private static final Pattern PART = Pattern.compile(
            "(?<word>[\\p{L}\\p{N}_]+(?:['’-][\\p{L}\\p{N}_]+)*)|(?<mark>[^\\p{L}\\p{N}_]+)");

    @Override
    public Lexeme parse(String source) {
        Lexeme lexeme = new Lexeme();
        Matcher matcher = PART.matcher(source);
        while (matcher.find()) {
            String word = matcher.group("word");
            if (word != null) {
                Word parsed = new Word();
                fill(parsed, word);
                lexeme.add(parsed);
            } else {
                PunctuationMark mark = new PunctuationMark();
                fill(mark, matcher.group("mark"));
                lexeme.add(mark);
            }
        }
        return lexeme;
    }

    private void fill(TextComposite<Symbol> composite, String value) {
        for (char c : value.toCharArray()) {
            composite.add(new Symbol(c));
        }
    }
}
