package com.epam.textparser.util;

public class LetterClassifier {

    private static final String VOWELS = "aeiou" + "AEIOU" + "аеёиоуыэюя" + "АЕЁИОУЫЭЮЯ";

    public boolean isVowel(char c) {
        return VOWELS.indexOf(c) >= 0;
    }

    public boolean isConsonant(char c) {
        return Character.isLetter(c) && !isVowel(c);
    }
}
