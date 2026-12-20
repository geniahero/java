package com.epam.textprocessing.service;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.epam.textprocessing.entity.PhoneMatch;
import com.epam.textprocessing.keypad.PhoneKeypad;

/**
 * Задача б): поиск в телефонном номере подстроки максимальной длины,
 * соответствующей слову из словаря.
 * Из нескольких слов одинаковой длины выбирается то, что левее в номере,
 * затем то, что раньше в словаре. Слова не из английских букв пропускаются.
 */
public class PhoneWordFinder {

    private static final Pattern NON_DIGIT = Pattern.compile("\\D");
    private static final Pattern WORD = Pattern.compile("[A-Za-z]+");

    private static final Comparator<PhoneMatch> BEST_MATCH = Comparator
            .comparingInt((PhoneMatch match) -> match.getLength())
            .thenComparingInt(match -> -match.getIndex());

    private final PhoneKeypad keypad = new PhoneKeypad();

    /**
     * Способ 1: методы класса String (replaceAll, matches, indexOf).
     */
    public Optional<PhoneMatch> findLongestWithString(String phone, List<String> dictionary) {
        requireArguments(phone, dictionary);
        String digits = phone.replaceAll("\\D", "");
        PhoneMatch best = null;
        for (String word : dictionary) {
            if (word == null || !word.matches("[A-Za-z]+")) {
                continue;
            }
            int index = digits.indexOf(keypad.encode(word));
            if (index < 0) {
                continue;
            }
            PhoneMatch candidate = new PhoneMatch(word, index);
            if (best == null || BEST_MATCH.compare(candidate, best) > 0) {
                best = candidate;
            }
        }
        return Optional.ofNullable(best);
    }

    /**
     * Способ 2: Stream (filter, map, max) и классы Pattern/Matcher.
     */
    public Optional<PhoneMatch> findLongestWithStream(String phone, List<String> dictionary) {
        requireArguments(phone, dictionary);
        String digits = NON_DIGIT.matcher(phone).replaceAll("");
        return dictionary.stream()
                .filter(Objects::nonNull)
                .filter(word -> WORD.matcher(word).matches())
                .map(word -> matchWord(word, digits))
                .flatMap(Optional::stream)
                .max(BEST_MATCH);
    }

    private Optional<PhoneMatch> matchWord(String word, String digits) {
        Matcher matcher = Pattern.compile(keypad.encode(word)).matcher(digits);
        return matcher.find() ? Optional.of(new PhoneMatch(word, matcher.start())) : Optional.empty();
    }

    private void requireArguments(String phone, List<String> dictionary) {
        if (phone == null || dictionary == null) {
            throw new IllegalArgumentException("Phone and dictionary must not be null");
        }
    }
}
