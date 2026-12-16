package com.epam.wordcount.service;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.epam.wordcount.function.WordCounter;

public class WordCountService {

    private static final String WORD_CHARS = "[\\p{L}\\p{N}_]";
    private static final Pattern TOKEN = Pattern.compile(WORD_CHARS + "+");
    private static final Pattern SEPARATOR = Pattern.compile("[^\\p{L}\\p{N}_]+");

    //Способ 1: реализация СОБСТВЕННОГО функционального интерфейса {@link WordCounter}.
    //Слова ищутся целиком, без учета регистра.
    public static final WordCounter CUSTOM_COUNTER = (text, word) -> {
        if (isBlank(word)) {
            return 0;
        }
        int count = 0;
        Matcher matcher = TOKEN.matcher(text);
        while (matcher.find()) {
            if (matcher.group().equalsIgnoreCase(word)) {
                count++;
            }
        }
        return count;
    };

    //Способ 2: реализация СТАНДАРТНОГО функционального интерфейса {@link BiFunction}.
    public static final BiFunction<String, String, Integer> STANDARD_COUNTER = (text, word) ->
            isBlank(word) ? 0 : (int) Arrays.stream(SEPARATOR.split(text))
                    .filter(token -> token.equalsIgnoreCase(word))
                    .count();

    //Результат вида [слово1-2, слово2-3, слово3-0] через собственный интерфейс.
    public String formatWithCustom(String text, List<String> words, WordCounter counter) {
        return format(words, word -> counter.count(text, word));
    }

    //Результат вида [слово1-2, слово2-3, слово3-0] через стандартный BiFunction.
    public String formatWithStandard(String text, List<String> words,
                                     BiFunction<String, String, Integer> counter) {
        return format(words, word -> counter.apply(text, word));
    }

    private String format(List<String> words, Function<String, Integer> countFunction) {
        return words.stream()
                .map(word -> word + "-" + countFunction.apply(word))
                .collect(Collectors.joining(", ", "[", "]"));
    }

    private static boolean isBlank(String word) {
        return word == null || word.trim().isEmpty();
    }
}
