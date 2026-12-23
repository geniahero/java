package com.epam.finance.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.Before;
import org.junit.Test;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.Expense;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.enums.TransactionType;
import com.epam.finance.repository.TransactionRepository;
import com.epam.finance.service.FinanceService;

public class FinanceControllerTest {

    private TransactionRepository repository;
    private FinanceController controller;

    @Before
    public void setUp() {
        repository = mock(TransactionRepository.class);
        controller = new FinanceController(new FinanceService(repository));
        controller.start();
    }

    private static TransactionForm expenseForm(String amount) {
        return new TransactionForm(TransactionType.EXPENSE, "21.12.2026", amount, Category.FOOD, "Обед",
                PaymentMethod.CARD.name());
    }

    @Test
    public void addTransactionCreatesExpenseAndSaves() {
        Transaction t = controller.addTransaction(expenseForm("1 250,50"));
        assertTrue(t instanceof Expense);
        assertEquals(1, t.getId());
        assertEquals(new BigDecimal("1250.50"), controller.getTotalExpense());
        verify(repository, times(1)).saveAll(any());
    }

    @Test
    public void addIncomeUpdatesBalance() {
        controller.addTransaction(new TransactionForm(TransactionType.INCOME, "01.12.2026", "1000",
                Category.SALARY, "", "Работа"));
        controller.addTransaction(expenseForm("300"));
        assertEquals(new BigDecimal("700"), controller.getBalance());
    }

    @Test
    public void badInputIsRejectedBeforeReachingRepository() {
        assertThrows(ValidationException.class, () -> controller.addTransaction(expenseForm("abc")));
        assertThrows(ValidationException.class, () -> controller.addTransaction(null));
        verify(repository, never()).saveAll(any());
    }

    @Test
    public void updateAndDeleteWork() {
        Transaction t = controller.addTransaction(expenseForm("10"));
        controller.updateTransaction(t.getId(), expenseForm("20"));
        assertEquals(new BigDecimal("20"), controller.getTotalExpense());
        controller.deleteTransaction(t.getId());
        assertEquals(0, controller.getTransactions(null, "").size());
    }

    @Test
    public void listenerIsNotifiedOnChange() {
        AtomicInteger notified = new AtomicInteger();
        controller.addListener(notified::incrementAndGet);
        controller.addTransaction(expenseForm("10"));
        assertEquals(1, notified.get());
    }

    @Test
    public void controllerOffersCategoriesAndReports() {
        assertTrue(controller.getCategories(TransactionType.INCOME).contains(Category.SALARY));
        assertEquals(3, controller.getReportStrategies().size());
    }
}
