package com.epam.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.TransactionType;

public class Income extends Transaction {

    public static final int MAX_SOURCE_LENGTH = 50;

    private String source;

    public Income(long id, LocalDate date, BigDecimal amount, Category category, String description,
                  String source) {
        super(id, date, amount, category, description);
        this.source = normalize(source);
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = normalize(source);
    }

    @Override
    public TransactionType getType() {
        return TransactionType.INCOME;
    }

    @Override
    public BigDecimal getSignedAmount() {
        return getAmount();
    }

    @Override
    public String getDetails() {
        return source;
    }

    @Override
    public String getExtraValue() {
        return source;
    }

    @Override
    protected void validateDetails() {
        if (source.length() > MAX_SOURCE_LENGTH) {
            throw new ValidationException("Источник не должен быть длиннее " + MAX_SOURCE_LENGTH + " символов");
        }
    }
}
