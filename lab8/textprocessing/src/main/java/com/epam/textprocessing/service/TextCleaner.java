package com.epam.textprocessing.service;

import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Задача а): удаление из текста части, заключенной между двумя символами.
 * Удаляются все фрагменты от начального символа до ближайшего конечного, включая сами символы.
 * Вложенность не поддерживается: "((a)b)" -> "b)".
 */
public class TextCleaner {

    /**
     * Способ 1: методы класса String (replaceAll с регулярным выражением).
     */
    public String removeBetweenWithString(String text, char start, char end) {
        requireText(text);
        return text.replaceAll(buildRegex(start, end), "");
    }

    /**
     * Способ 2: Stream. Pattern.splitAsStream делит текст по найденным фрагментам,
     * оставшиеся части склеиваются обратно.
     */
    public String removeBetweenWithStream(String text, char start, char end) {
        requireText(text);
        return Pattern.compile(buildRegex(start, end))
                .splitAsStream(text)
                .collect(Collectors.joining());
    }

    private String buildRegex(char start, char end) {
        return "(?s)" + Pattern.quote(String.valueOf(start)) + ".*?" + Pattern.quote(String.valueOf(end));
    }

    private void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
