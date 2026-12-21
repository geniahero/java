package com.epam.textparser.service;

import java.util.List;
import java.util.stream.Collectors;

import com.epam.textparser.comparator.VowelWordComparator;
import com.epam.textparser.entity.Text;
import com.epam.textparser.entity.Word;
import com.epam.textparser.util.LetterClassifier;

public class WordService {

    private final LetterClassifier classifier = new LetterClassifier();
    private final VowelWordComparator comparator = new VowelWordComparator(classifier);

    /**
     * Все слова текста в порядке следования.
     */
    public List<Word> extractWords(Text text) {
        return text.getComponents().stream()
                .flatMap(paragraph -> paragraph.getComponents().stream())
                .flatMap(sentence -> sentence.getComponents().stream())
                .flatMap(lexeme -> lexeme.getComponents().stream())
                .filter(Word.class::isInstance)
                .map(Word.class::cast)
                .collect(Collectors.toList());
    }

    /**
     * Слова, начинающиеся с гласной буквы, по алфавиту первой согласной буквы слова.
     */
    public List<Word> sortVowelWords(Text text) {
        return extractWords(text).stream()
                .filter(this::startsWithVowel)
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Склеивает слова в текст: между словами ровно один пробел.
     */
    public String format(List<Word> words) {
        return words.stream()
                .map(Word::getValue)
                .collect(Collectors.joining(" "));
    }

    private boolean startsWithVowel(Word word) {
        return !word.getComponents().isEmpty()
                && classifier.isVowel(word.getComponents().get(0).getValue());
    }
}
