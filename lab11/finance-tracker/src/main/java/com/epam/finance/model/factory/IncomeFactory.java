package com.epam.finance.model.factory;

import com.epam.finance.model.Income;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.TransactionData;

public class IncomeFactory extends TransactionFactory {

    @Override
    public Transaction create(TransactionData data) {
        return new Income(data.getId(), data.getDate(), data.getAmount(), data.getCategory(),
                data.getDescription(), data.getExtra());
    }
}
