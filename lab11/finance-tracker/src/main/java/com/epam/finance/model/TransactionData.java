package com.epam.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.epam.finance.model.enums.Category;

public class TransactionData {

    private final long id;
    private final LocalDate date;
    private final BigDecimal amount;
    private final Category category;
    private final String description;
    private final String extra;

    public TransactionData(long id, LocalDate date, BigDecimal amount, Category category,
                           String description, String extra) {
        this.id = id;
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.extra = extra;
    }

    public long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getExtra() {
        return extra;
    }
}
