package com.epam.finance.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.LocalDate;

import org.junit.Test;

import com.epam.finance.exception.ValidationException;

public class TransactionInputParserTest {

    private final TransactionInputParser parser = new TransactionInputParser();

    @Test
    public void parsesRussianAndIsoDates() {
        assertEquals(LocalDate.of(2026, 12, 21), parser.parseDate("21.12.2026"));
        assertEquals(LocalDate.of(2026, 12, 21), parser.parseDate(" 2026-12-21 "));
    }

    @Test
    public void rejectsImpossibleDate() {
        assertThrows(ValidationException.class, () -> parser.parseDate("31.02.2026"));
    }

    @Test
    public void rejectsGarbageAndEmptyDate() {
        assertThrows(ValidationException.class, () -> parser.parseDate("вчера"));
        assertThrows(ValidationException.class, () -> parser.parseDate(""));
        assertThrows(ValidationException.class, () -> parser.parseDate(null));
    }

    @Test
    public void rejectsBadAmounts() {
        for (String bad : new String[] {"", "abc", "-5", "1.2.3", "12e3", "1,2,3"}) {
            assertThrows(bad, ValidationException.class, () -> parser.parseAmount(bad));
        }
        assertThrows(ValidationException.class, () -> parser.parseAmount(null));
    }

    @Test
    public void errorMessageIsReadableAndHasNoTechnicalDetails() {
        ValidationException e = assertThrows(ValidationException.class, () -> parser.parseAmount("abc"));
        assertEquals("Сумма должна быть положительным числом, например 1250.50", e.getMessage());
    }
}
