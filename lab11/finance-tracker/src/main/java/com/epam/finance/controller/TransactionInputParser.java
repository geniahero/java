package com.epam.finance.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.TransactionData;

public class TransactionInputParser {

    private static final DateTimeFormatter RUSSIAN_DATE = DateTimeFormatter.ofPattern("dd.MM.uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private static final Pattern AMOUNT = Pattern.compile("\\d+(\\.\\d+)?");

    public TransactionData parse(long id, TransactionForm form) {
        if (form == null) {
            throw new ValidationException("Форма не заполнена");
        }
        return new TransactionData(id, parseDate(form.getDate()), parseAmount(form.getAmount()),
                form.getCategory(), form.getDescription(), form.getExtra());
    }

    /** Принимает дд.мм.гггг и гггг-мм-дд. */
    public LocalDate parseDate(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("Введите дату");
        }
        String value = text.trim();
        try {
            return value.contains(".") ? LocalDate.parse(value, RUSSIAN_DATE) : LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            throw new ValidationException("Дата должна быть настоящей и в формате дд.мм.гггг, например 21.12.2026");
        }
    }

    /** Принимает 1250.50, 1250,50 и 1 250,50: пробелы убираются, запятая заменяется на точку. */
    public BigDecimal parseAmount(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("Введите сумму");
        }
        String value = text.replaceAll("[\\s\\u00A0]", "").replace(',', '.');
        if (!AMOUNT.matcher(value).matches()) {
            throw new ValidationException("Сумма должна быть положительным числом, например 1250.50");
        }
        return new BigDecimal(value);
    }
}
