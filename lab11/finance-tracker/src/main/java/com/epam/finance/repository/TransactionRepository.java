package com.epam.finance.repository;

import java.util.List;

import com.epam.finance.model.Transaction;

public interface TransactionRepository {

    List<Transaction> loadAll();

    void saveAll(List<Transaction> transactions);
}
