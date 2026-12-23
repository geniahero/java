package com.epam.finance.model.factory;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.Expense;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.TransactionData;
import com.epam.finance.model.enums.PaymentMethod;

public class ExpenseFactory extends TransactionFactory {

    @Override
    public Transaction create(TransactionData data) {
        return new Expense(data.getId(), data.getDate(), data.getAmount(), data.getCategory(),
                data.getDescription(), parsePaymentMethod(data.getExtra()));
    }

    private PaymentMethod parsePaymentMethod(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Способ оплаты не выбран");
        }
        try {
            return PaymentMethod.valueOf(name.trim());
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Неизвестный способ оплаты: " + name);
        }
    }
}
