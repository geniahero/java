package com.epam.finance.model.report;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.TransactionType;

public class SummaryReport implements ReportStrategy {

    @Override
    public String getName() {
        return "Общий итог";
    }

    @Override
    public Map<String, BigDecimal> build(List<Transaction> transactions) {
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.INCOME) {
                income = income.add(transaction.getAmount());
            } else {
                expense = expense.add(transaction.getAmount());
            }
        }
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        result.put("Доходы", income);
        result.put("Расходы", expense);
        result.put("Баланс", income.subtract(expense));
        return result;
    }

    @Override
    public String toString() {
        return getName();
    }
}
