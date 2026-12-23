package com.epam.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.enums.TransactionType;

public class Expense extends Transaction {

    private PaymentMethod paymentMethod;

    public Expense(long id, LocalDate date, BigDecimal amount, Category category, String description,
                   PaymentMethod paymentMethod) {
        super(id, date, amount, category, description);
        this.paymentMethod = paymentMethod;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public TransactionType getType() {
        return TransactionType.EXPENSE;
    }

    @Override
    public BigDecimal getSignedAmount() {
        return getAmount().negate();
    }

    @Override
    public String getDetails() {
        return paymentMethod == null ? "" : paymentMethod.getDisplayName();
    }

    @Override
    public String getExtraValue() {
        return paymentMethod == null ? "" : paymentMethod.name();
    }

    @Override
    protected void validateDetails() {
        if (paymentMethod == null) {
            throw new ValidationException("Способ оплаты не выбран");
        }
    }
}
