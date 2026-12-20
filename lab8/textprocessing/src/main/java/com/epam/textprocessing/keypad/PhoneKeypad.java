package com.epam.textprocessing.keypad;

import java.util.HashMap;
import java.util.Map;

/**
 * Клавиатура телефона: 2 - ABC, 3 - DEF, 4 - GHI, 5 - JKL, 6 - MNO, 7 - PQRS, 8 - TUV, 9 - WXYZ.
 */
public class PhoneKeypad {

    private static final String[] LETTERS = {"ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"};
    private static final char FIRST_DIGIT = '2';

    private final Map<Character, Character> letterToDigit = new HashMap<>();

    public PhoneKeypad() {
        for (int i = 0; i < LETTERS.length; i++) {
            for (char letter : LETTERS[i].toCharArray()) {
                letterToDigit.put(letter, (char) (FIRST_DIGIT + i));
            }
        }
    }

    public String encode(String word) {
        StringBuilder digits = new StringBuilder();
        for (char letter : word.toCharArray()) {
            Character digit = letterToDigit.get(Character.toUpperCase(letter));
            if (digit == null) {
                throw new IllegalArgumentException("Unsupported character '" + letter + "' in word: " + word);
            }
            digits.append(digit);
        }
        return digits.toString();
    }
}
