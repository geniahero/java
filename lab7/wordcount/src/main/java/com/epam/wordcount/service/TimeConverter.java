package com.epam.wordcount.service;

import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Перевод времени из 12-часового формата в 24-часовой.
 * Принимает "hh:mm:ss AM/PM" и "hh:mm AM/PM": час с нулем или без, секунды необязательны,
 * пробел перед AM/PM необязателен, регистр не важен. Секунды в результате остаются, если были.
 */
public class TimeConverter {

    private static final Pattern TIME_12H =
            Pattern.compile("^(0?[1-9]|1[0-2]):([0-5]\\d)(?::([0-5]\\d))?\\s*([AaPp])[Mm]$");

    private static final int NOON = 12;

    /**
     * Лямбда-выражение: строка 12-часового формата -> строка 24-часового формата.
     * 12:xx AM становится 00:xx, 12:xx PM остается 12:xx, остальное после полудня +12 часов.
     */
    public static final UnaryOperator<String> TO_24_HOUR = value -> {
        if (value == null) {
            throw new IllegalArgumentException("Time must not be null");
        }
        Matcher matcher = TIME_12H.matcher(value.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Wrong 12-hour time: '" + value + "'");
        }
        int hour = Integer.parseInt(matcher.group(1)) % NOON;
        if (Character.toUpperCase(matcher.group(4).charAt(0)) == 'P') {
            hour += NOON;
        }
        String seconds = matcher.group(3) == null ? "" : ":" + matcher.group(3);
        return String.format("%02d:%s%s", hour, matcher.group(2), seconds);
    };

    public String convert(String time) {
        return TO_24_HOUR.apply(time);
    }
}
