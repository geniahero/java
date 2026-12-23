package com.epam.finance.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

import org.junit.Test;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.enums.TransactionType;

public class TransactionTest {

    private static final LocalDate DATE = LocalDate.of(2026, 12, 1);

    private Expense expense(String amount) {
        return new Expense(1, DATE, new BigDecimal(amount), Category.FOOD, "Хлеб", PaymentMethod.CASH);
    }

    private Income income(String amount) {
        return new Income(2, DATE, new BigDecimal(amount), Category.SALARY, "Аванс", "Работа");
    }

    @Test
    public void validExpensePassesValidation() {
        expense("100.50").validate();
    }

    @Test
    public void validIncomePassesValidation() {
        income("2500").validate();
    }

    @Test
    public void expenseIsNegativeAndIncomeIsPositive() {
        assertEquals(new BigDecimal("-100.50"), expense("100.50").getSignedAmount());
        assertEquals(new BigDecimal("2500"), income("2500").getSignedAmount());
    }

    @Test
    public void typesAreReportedByPolymorphism() {
        assertEquals(TransactionType.EXPENSE, expense("1").getType());
        assertEquals(TransactionType.INCOME, income("1").getType());
        assertEquals("Наличные", expense("1").getDetails());
        assertEquals("Работа", income("1").getDetails());
    }

    @Test
    public void zeroAmountIsRejected() {
        assertThrows(ValidationException.class, () -> expense("0").validate());
    }

    @Test
    public void negativeAmountIsRejected() {
        assertThrows(ValidationException.class, () -> expense("-5").validate());
    }

    @Test
    public void threeDecimalDigitsAreRejected() {
        assertThrows(ValidationException.class, () -> expense("1.234").validate());
    }

    @Test
    public void trailingZerosAreNotCountedAsDecimals() {
        expense("1.2300").validate();
    }

    @Test
    public void tooBigAmountIsRejected() {
        assertThrows(ValidationException.class, () -> expense("1000000001").validate());
    }

    @Test
    public void nullDateIsRejected() {
        Expense e = new Expense(1, null, BigDecimal.TEN, Category.FOOD, "x", PaymentMethod.CARD);
        assertThrows(ValidationException.class, e::validate);
    }

    @Test
    public void categoryOfWrongTypeIsRejected() {
        Expense e = new Expense(1, DATE, BigDecimal.TEN, Category.SALARY, "x", PaymentMethod.CARD);
        ValidationException ex = assertThrows(ValidationException.class, e::validate);
        assertTrue(ex.getMessage().length() > 0);
    }

    @Test
    public void tooLongDescriptionIsRejected() {
        char[] chars = new char[Transaction.MAX_DESCRIPTION_LENGTH + 1];
        Arrays.fill(chars, 'a');
        Expense e = new Expense(1, DATE, BigDecimal.TEN, Category.FOOD, new String(chars), PaymentMethod.CARD);
        assertThrows(ValidationException.class, e::validate);
    }

    @Test
    public void missingPaymentMethodIsRejected() {
        Expense e = new Expense(1, DATE, BigDecimal.TEN, Category.FOOD, "x", null);
        assertThrows(ValidationException.class, e::validate);
    }

    @Test
    public void descriptionIsNormalized() {
        Expense e = new Expense(1, DATE, BigDecimal.TEN, Category.FOOD, "  a\nb  ", PaymentMethod.CARD);
        assertEquals("a b", e.getDescription());
        assertEquals("", new Expense(1, DATE, BigDecimal.TEN, Category.FOOD, null, PaymentMethod.CARD)
                .getDescription());
    }

    @Test
    public void equalsUsesIdAndClass() {
        Expense a = expense("1");
        Expense same = new Expense(1, DATE, BigDecimal.TEN, Category.HEALTH, "y", PaymentMethod.CARD);
        assertEquals(a, same);
        assertEquals(a.hashCode(), same.hashCode());
        assertNotEquals(a, income("1"));
    }

    @Test
    public void csvFieldsContainAllData() {
        assertEquals(Arrays.asList("EXPENSE", "1", "2026-12-01", "100.50", "FOOD", "Хлеб", "CASH"),
                expense("100.50").toCsvFields());
    }
}
