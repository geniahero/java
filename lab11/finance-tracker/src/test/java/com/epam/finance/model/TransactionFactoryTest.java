package com.epam.finance.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.Test;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.enums.TransactionType;
import com.epam.finance.model.factory.TransactionFactory;

public class TransactionFactoryTest {

    private static TransactionData data(Category category, String extra) {
        return new TransactionData(5, LocalDate.of(2026, 1, 2), new BigDecimal("10"), category, "d", extra);
    }

    @Test
    public void incomeFactoryCreatesIncome() {
        Transaction t = TransactionFactory.forType(TransactionType.INCOME).create(data(Category.SALARY, "Работа"));
        assertTrue(t instanceof Income);
        assertEquals("Работа", ((Income) t).getSource());
    }

    @Test
    public void expenseFactoryCreatesExpenseWithPaymentMethod() {
        Transaction t = TransactionFactory.forType(TransactionType.EXPENSE).create(data(Category.FOOD, "CARD"));
        assertTrue(t instanceof Expense);
        assertEquals(PaymentMethod.CARD, ((Expense) t).getPaymentMethod());
    }

    @Test
    public void unknownPaymentMethodIsRejected() {
        TransactionFactory factory = TransactionFactory.forType(TransactionType.EXPENSE);
        assertThrows(ValidationException.class, () -> factory.create(data(Category.FOOD, "BITCOIN")));
    }

    @Test
    public void emptyPaymentMethodIsRejected() {
        TransactionFactory factory = TransactionFactory.forType(TransactionType.EXPENSE);
        assertThrows(ValidationException.class, () -> factory.create(data(Category.FOOD, "")));
    }

    @Test
    public void nullTypeIsRejected() {
        assertThrows(ValidationException.class, () -> TransactionFactory.forType(null));
    }

    @Test
    public void categoriesAreGroupedByType() {
        assertTrue(Category.forType(TransactionType.INCOME).contains(Category.SALARY));
        assertTrue(!Category.forType(TransactionType.INCOME).contains(Category.FOOD));
        assertEquals(TransactionType.EXPENSE, Category.FOOD.getType());
    }
}
