package com.epam.finance.controller;

import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.TransactionType;

public class TransactionForm {

    private final TransactionType type;
    private final String date;
    private final String amount;
    private final Category category;
    private final String description;
    private final String extra;

    public TransactionForm(TransactionType type, String date, String amount, Category category,
                           String description, String extra) {
        this.type = type;
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.extra = extra;
    }

    public TransactionType getType() {
        return type;
    }

    public String getDate() {
        return date;
    }

    public String getAmount() {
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
