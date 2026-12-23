package com.epam.finance.controller;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.TransactionType;
import com.epam.finance.model.factory.TransactionFactory;
import com.epam.finance.model.report.ByCategoryReport;
import com.epam.finance.model.report.ByMonthReport;
import com.epam.finance.model.report.ReportStrategy;
import com.epam.finance.model.report.SummaryReport;
import com.epam.finance.service.FinanceService;
import com.epam.finance.service.TransactionListener;

public class FinanceController {

    private final FinanceService service;
    private final TransactionInputParser parser;

    public FinanceController(FinanceService service) {
        this(service, new TransactionInputParser());
    }

    public FinanceController(FinanceService service, TransactionInputParser parser) {
        this.service = service;
        this.parser = parser;
    }

    public void start() {
        service.load();
    }

    public void addListener(TransactionListener listener) {
        service.addListener(listener);
    }

    public Transaction addTransaction(TransactionForm form) {
        Transaction transaction = createTransaction(service.nextId(), form);
        service.add(transaction);
        return transaction;
    }

    public Transaction updateTransaction(long id, TransactionForm form) {
        Transaction transaction = createTransaction(id, form);
        service.update(transaction);
        return transaction;
    }

    public void deleteTransaction(long id) {
        service.delete(id);
    }

    public List<Transaction> getTransactions(TransactionType type, String text) {
        return service.search(type, text);
    }

    public BigDecimal getBalance() {
        return service.balance();
    }

    public BigDecimal getTotalIncome() {
        return service.totalIncome();
    }

    public BigDecimal getTotalExpense() {
        return service.totalExpense();
    }

    public List<Category> getCategories(TransactionType type) {
        return Category.forType(type);
    }

    public List<ReportStrategy> getReportStrategies() {
        return Arrays.asList(new SummaryReport(), new ByCategoryReport(), new ByMonthReport());
    }

    public Map<String, BigDecimal> buildReport(ReportStrategy strategy) {
        return service.buildReport(strategy);
    }

    private Transaction createTransaction(long id, TransactionForm form) {
        if (form == null) {
            throw new ValidationException("Форма не заполнена");
        }
        return TransactionFactory.forType(form.getType()).create(parser.parse(id, form));
    }
}
