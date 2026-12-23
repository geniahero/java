package com.epam.finance.view;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

import org.junit.Test;

import com.epam.finance.model.Expense;
import com.epam.finance.model.Income;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;

public class TransactionTableModelTest {

    @Test
    public void formatsMoneyWithTwoDecimals() {
        assertEquals("1250.00", TransactionTableModel.formatMoney(new BigDecimal("1250")));
        assertEquals("0.10", TransactionTableModel.formatMoney(new BigDecimal("0.1")));
    }

    @Test
    public void formatsSignedAmounts() {
        assertEquals("+5.00", TransactionTableModel.formatSigned(new BigDecimal("5")));
        assertEquals("-5.00", TransactionTableModel.formatSigned(new BigDecimal("-5")));
    }

    @Test
    public void tableShowsTransactionValues() {
        TransactionTableModel model = new TransactionTableModel();
        model.setRows(Arrays.asList(
                new Income(1, LocalDate.of(2026, 12, 5), new BigDecimal("100"), Category.SALARY, "Аванс", "Работа"),
                new Expense(2, LocalDate.of(2026, 12, 6), new BigDecimal("40.5"), Category.FOOD, "Хлеб",
                        PaymentMethod.CASH)));
        assertEquals(2, model.getRowCount());
        assertEquals(6, model.getColumnCount());
        assertEquals("05.12.2026", model.getValueAt(0, 0));
        assertEquals("+100.00", model.getValueAt(0, 3));
        assertEquals("-40.50", model.getValueAt(1, 3));
        assertEquals("Наличные", model.getValueAt(1, 5));
        assertEquals(2, model.getTransactionAt(1).getId());
    }
}
