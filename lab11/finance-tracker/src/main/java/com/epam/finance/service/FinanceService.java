package com.epam.finance.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.finance.exception.StorageException;
import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.TransactionType;
import com.epam.finance.model.report.ReportStrategy;
import com.epam.finance.repository.TransactionRepository;

public class FinanceService {

    private static final Logger LOGGER = LogManager.getLogger(FinanceService.class);
    private static final Comparator<Transaction> NEWEST_FIRST = Comparator
            .comparing(Transaction::getDate).reversed()
            .thenComparing(Transaction::getId, Comparator.reverseOrder());

    private final TransactionRepository repository;
    private final List<Transaction> transactions = new ArrayList<>();
    private final List<TransactionListener> listeners = new CopyOnWriteArrayList<>();

    public FinanceService(TransactionRepository repository) {
        this.repository = repository;
    }

    public void addListener(TransactionListener listener) {
        listeners.add(listener);
    }

    public void removeListener(TransactionListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (TransactionListener listener : listeners) {
            listener.transactionsChanged();
        }
    }

    public void load() {
        List<Transaction> loaded = repository.loadAll();
        transactions.clear();
        transactions.addAll(loaded);
        LOGGER.info("Service loaded {} transactions", transactions.size());
        notifyListeners();
    }

    public List<Transaction> getAll() {
        List<Transaction> copy = new ArrayList<>(transactions);
        copy.sort(NEWEST_FIRST);
        return copy;
    }

    public Optional<Transaction> findById(long id) {
        return transactions.stream().filter(transaction -> transaction.getId() == id).findFirst();
    }

    public long nextId() {
        return transactions.stream().mapToLong(Transaction::getId).max().orElse(0L) + 1;
    }

    public void add(Transaction transaction) {
        check(transaction);
        if (findById(transaction.getId()).isPresent()) {
            throw new ValidationException("Операция с номером " + transaction.getId() + " уже существует");
        }
        transactions.add(transaction);
        persist(() -> transactions.remove(transaction));
        LOGGER.debug("Added {}", transaction);
        notifyListeners();
    }

    public void update(Transaction transaction) {
        check(transaction);
        int index = indexOf(transaction.getId());
        Transaction old = transactions.set(index, transaction);
        persist(() -> transactions.set(index, old));
        LOGGER.debug("Updated {}", transaction);
        notifyListeners();
    }

    public void delete(long id) {
        int index = indexOf(id);
        Transaction removed = transactions.remove(index);
        persist(() -> transactions.add(index, removed));
        LOGGER.debug("Deleted {}", removed);
        notifyListeners();
    }

    private void check(Transaction transaction) {
        if (transaction == null) {
            throw new ValidationException("Операция не задана");
        }
        try {
            transaction.validate();
        } catch (ValidationException e) {
            LOGGER.warn("Transaction {} rejected: {}", transaction.getId(), e.getMessage());
            throw e;
        }
    }

    private int indexOf(long id) {
        for (int i = 0; i < transactions.size(); i++) {
            if (transactions.get(i).getId() == id) {
                return i;
            }
        }
        LOGGER.warn("Transaction {} not found", id);
        throw new ValidationException("Операция с номером " + id + " не найдена");
    }

    private void persist(Runnable rollback) {
        try {
            repository.saveAll(new ArrayList<>(transactions));
        } catch (StorageException e) {
            rollback.run();
            LOGGER.error("Save failed, change rolled back: {}", e.getMessage());
            throw e;
        }
    }

    /**
     * Поиск по типу (null: любой) и тексту (в описании, категории и дополнительном поле).
     */
    public List<Transaction> search(TransactionType type, String text) {
        String needle = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
        return getAll().stream()
                .filter(transaction -> type == null || transaction.getType() == type)
                .filter(transaction -> needle.isEmpty() || contains(transaction, needle))
                .collect(Collectors.toList());
    }

    private boolean contains(Transaction transaction, String needle) {
        return transaction.getDescription().toLowerCase(Locale.ROOT).contains(needle)
                || transaction.getCategory().getDisplayName().toLowerCase(Locale.ROOT).contains(needle)
                || transaction.getDetails().toLowerCase(Locale.ROOT).contains(needle);
    }

    public BigDecimal totalIncome() {
        return total(TransactionType.INCOME);
    }

    public BigDecimal totalExpense() {
        return total(TransactionType.EXPENSE);
    }

    public BigDecimal balance() {
        return totalIncome().subtract(totalExpense());
    }

    private BigDecimal total(TransactionType type) {
        return transactions.stream()
                .filter(transaction -> transaction.getType() == type)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, BigDecimal> buildReport(ReportStrategy strategy) {
        return strategy.build(getAll());
    }
}
