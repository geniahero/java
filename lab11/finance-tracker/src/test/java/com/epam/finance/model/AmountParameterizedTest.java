package com.epam.finance.model;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

import com.epam.finance.controller.TransactionInputParser;

/** Параметризованный тест: разные записи суммы дают одно и то же число. */
@RunWith(Parameterized.class)
public class AmountParameterizedTest {

    @Parameters(name = "{0} -> {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            {"1250.50", "1250.50"},
            {"1250,50", "1250.50"},
            {"1 250,50", "1250.50"},
            {"  99  ", "99"},
            {"0.01", "0.01"},
            {"1\u00A0000", "1000"},
        });
    }

    private final String input;
    private final String expected;

    public AmountParameterizedTest(String input, String expected) {
        this.input = input;
        this.expected = expected;
    }

    @Test
    public void parsesAmount() {
        assertEquals(new BigDecimal(expected), new TransactionInputParser().parseAmount(input));
    }
}
