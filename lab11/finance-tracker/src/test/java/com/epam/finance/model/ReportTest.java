package com.epam.finance.model;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.report.ByCategoryReport;
import com.epam.finance.model.report.ByMonthReport;
import com.epam.finance.model.report.SummaryReport;

public class ReportTest {

    private final List<Transaction> data = Arrays.asList(
            new Income(1, LocalDate.of(2026, 10, 5), new BigDecimal("1000"), Category.SALARY, "", "Работа"),
            new Expense(2, LocalDate.of(2026, 10, 6), new BigDecimal("100"), Category.FOOD, "", PaymentMethod.CASH),
            new Expense(3, LocalDate.of(2026, 11, 6), new BigDecimal("300"), Category.HOUSING, "", PaymentMethod.CARD),
            new Expense(4, LocalDate.of(2026, 11, 7), new BigDecimal("50"), Category.FOOD, "", PaymentMethod.CARD));

    @Test
    public void summaryCountsIncomeExpenseAndBalance() {
        Map<String, BigDecimal> r = new SummaryReport().build(data);
        assertEquals(new BigDecimal("1000"), r.get("Доходы"));
        assertEquals(new BigDecimal("450"), r.get("Расходы"));
        assertEquals(new BigDecimal("550"), r.get("Баланс"));
    }

    @Test
    public void byCategorySumsExpensesDescending() {
        Map<String, BigDecimal> r = new ByCategoryReport().build(data);
        assertEquals(Arrays.asList("Жильё", "Еда"), new ArrayList<>(r.keySet()));
        assertEquals(new BigDecimal("150"), r.get("Еда"));
    }

    @Test
    public void byMonthSumsSignedAmounts() {
        Map<String, BigDecimal> r = new ByMonthReport().build(data);
        assertEquals(Arrays.asList("2026-10", "2026-11"), new ArrayList<>(r.keySet()));
        assertEquals(new BigDecimal("900"), r.get("2026-10"));
        assertEquals(new BigDecimal("-350"), r.get("2026-11"));
    }

    @Test
    public void emptyListGivesZeroSummary() {
        Map<String, BigDecimal> r = new SummaryReport().build(new ArrayList<>());
        assertEquals(0, r.get("Баланс").signum());
    }
}
