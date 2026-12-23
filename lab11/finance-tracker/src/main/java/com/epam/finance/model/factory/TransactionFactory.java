package com.epam.finance.model.factory;

import com.epam.finance.exception.ValidationException;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.TransactionData;
import com.epam.finance.model.enums.TransactionType;

public abstract class TransactionFactory {

    public abstract Transaction create(TransactionData data);

    /**
     * Возвращает фабрику для заданного типа операции.
     *
     * @throws ValidationException если тип не задан
     */
    public static TransactionFactory forType(TransactionType type) {
        if (type == null) {
            throw new ValidationException("Тип операции не выбран");
        }
        return type == TransactionType.INCOME ? new IncomeFactory() : new ExpenseFactory();
    }
}
