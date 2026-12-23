package com.epam.finance.service;

@FunctionalInterface
public interface TransactionListener {

    void transactionsChanged();
}
