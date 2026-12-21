package com.epam.textparser.comparator;

import java.util.Comparator;

import com.epam.textparser.entity.Symbol;
import com.epam.textparser.entity.Word;
import com.epam.textparser.util.LetterClassifier;

/**
 * Сравнивает слова по первой согласной букве (без учета регистра).
 * Слова без согласных идут первыми. При равных согласных слова
 * упорядочиваются по алфавиту целиком.
 */
public class VowelWordComparator implements Comparator<Word> {

    private static final char NO_CONSONANT = '\0';

    private final LetterClassifier classifier;

    public VowelWordComparator(LetterClassifier classifier) {
        this.classifier = classifier;
    }

    @Override
    public int compare(Word first, Word second) {
        int result = Character.compare(firstConsonant(first), firstConsonant(second));
        if (result != 0) {
            return result;
        }
        return first.getValue().compareToIgnoreCase(second.getValue());
    }

    private char firstConsonant(Word word) {
        for (Symbol symbol : word.getComponents()) {
            if (classifier.isConsonant(symbol.getValue())) {
                return Character.toLowerCase(symbol.getValue());
            }
        }
        return NO_CONSONANT;
    }
}
