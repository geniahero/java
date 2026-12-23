package com.epam.finance.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.Before;
import org.junit.Test;

import com.epam.finance.exception.StorageException;
import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.Expense;
import com.epam.finance.model.Income;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.enums.TransactionType;
import com.epam.finance.model.report.SummaryReport;
import com.epam.finance.repository.TransactionRepository;

public class FinanceServiceTest {

    private TransactionRepository repository;
    private FinanceService service;

    private static Income income(long id, String amount, int day) {
        return new Income(id, LocalDate.of(2026, 12, day), new BigDecimal(amount), Category.SALARY, "Зарплата", "Работа");
    }

    private static Expense expense(long id, String amount, int day, String text) {
        return new Expense(id, LocalDate.of(2026, 12, day), new BigDecimal(amount), Category.FOOD, text,
                PaymentMethod.CARD);
    }

    @Before
    public void setUp() {
        repository = mock(TransactionRepository.class);
        when(repository.loadAll()).thenReturn(new ArrayList<Transaction>(Arrays.asList(
                income(1, "1000", 1), expense(2, "300", 2, "Молоко"), expense(3, "50", 3, "Хлеб"))));
        service = new FinanceService(repository);
        service.load();
    }

    @Test
    public void loadReadsFromRepositoryOnce() {
        verify(repository, times(1)).loadAll();
        assertEquals(3, service.getAll().size());
    }

    @Test
    public void getAllIsSortedNewestFirst() {
        assertEquals(3, service.getAll().get(0).getId());
        assertEquals(1, service.getAll().get(2).getId());
    }

    @Test
    public void totalsAndBalance() {
        assertEquals(new BigDecimal("1000"), service.totalIncome());
        assertEquals(new BigDecimal("350"), service.totalExpense());
        assertEquals(new BigDecimal("650"), service.balance());
    }

    @Test
    public void nextIdIsMaxPlusOne() {
        assertEquals(4, service.nextId());
    }

    @Test
    public void addSavesAndNotifiesListener() {
        AtomicInteger notified = new AtomicInteger();
        service.addListener(notified::incrementAndGet);
        service.add(expense(4, "10", 4, "Чай"));
        assertEquals(4, service.getAll().size());
        assertEquals(1, notified.get());
        verify(repository, times(1)).saveAll(any());
    }

    @Test
    public void removedListenerIsNotNotified() {
        AtomicInteger notified = new AtomicInteger();
        TransactionListener listener = notified::incrementAndGet;
        service.addListener(listener);
        service.removeListener(listener);
        service.delete(1);
        assertEquals(0, notified.get());
    }

    @Test
    public void invalidTransactionIsRejectedAndNotSaved() {
        assertThrows(ValidationException.class, () -> service.add(expense(4, "-1", 4, "bad")));
        assertEquals(3, service.getAll().size());
        verify(repository, never()).saveAll(any());
    }

    @Test
    public void duplicateIdIsRejected() {
        assertThrows(ValidationException.class, () -> service.add(expense(2, "10", 4, "dup")));
    }

    @Test
    public void nullTransactionIsRejected() {
        assertThrows(ValidationException.class, () -> service.add(null));
    }

    @Test
    public void updateReplacesTransaction() {
        service.update(expense(2, "999", 2, "Новое"));
        assertEquals(new BigDecimal("999"), service.findById(2).get().getAmount());
        assertEquals(3, service.getAll().size());
    }

    @Test
    public void updateOfUnknownIdIsRejected() {
        assertThrows(ValidationException.class, () -> service.update(expense(77, "1", 2, "x")));
    }

    @Test
    public void deleteRemovesTransaction() {
        service.delete(2);
        assertFalse(service.findById(2).isPresent());
        verify(repository, times(1)).saveAll(any());
    }

    @Test
    public void deleteOfUnknownIdIsRejected() {
        assertThrows(ValidationException.class, () -> service.delete(77));
    }

    @Test
    public void failedSaveRollsBackAddAndDoesNotNotify() {
        doThrow(new StorageException("disk full")).when(repository).saveAll(any());
        AtomicInteger notified = new AtomicInteger();
        service.addListener(notified::incrementAndGet);
        assertThrows(StorageException.class, () -> service.add(expense(4, "10", 4, "Чай")));
        assertEquals(3, service.getAll().size());
        assertEquals(0, notified.get());
    }

    @Test
    public void failedSaveRollsBackDeleteAndUpdate() {
        doThrow(new StorageException("disk full")).when(repository).saveAll(any());
        assertThrows(StorageException.class, () -> service.delete(2));
        assertTrue(service.findById(2).isPresent());
        assertThrows(StorageException.class, () -> service.update(expense(2, "999", 2, "Новое")));
        assertEquals(new BigDecimal("300"), service.findById(2).get().getAmount());
    }

    @Test
    public void searchFiltersByTypeAndText() {
        assertEquals(2, service.search(TransactionType.EXPENSE, null).size());
        assertEquals(1, service.search(null, "молоко").size());
        assertEquals(1, service.search(TransactionType.INCOME, "работ").size());
        assertEquals(0, service.search(TransactionType.INCOME, "молоко").size());
        assertEquals(3, service.search(null, "  ").size());
    }

    @Test
    public void reportIsBuiltByStrategy() {
        assertEquals(new BigDecimal("650"), service.buildReport(new SummaryReport()).get("Баланс"));
    }

    @Test
    public void loadFailurePropagates() {
        TransactionRepository broken = mock(TransactionRepository.class);
        when(broken.loadAll()).thenThrow(new StorageException("no file"));
        assertThrows(StorageException.class, () -> new FinanceService(broken).load());
    }
}
