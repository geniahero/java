package com.epam.finance.model.report;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.epam.finance.model.Transaction;

public class ByMonthReport implements ReportStrategy {

    @Override
    public String getName() {
        return "Баланс по месяцам";
    }

    @Override
    public Map<String, BigDecimal> build(List<Transaction> transactions) {
        Map<String, BigDecimal> result = new TreeMap<>();
        for (Transaction transaction : transactions) {
            String month = YearMonth.from(transaction.getDate()).toString();
            result.merge(month, transaction.getSignedAmount(), BigDecimal::add);
        }
        return result;
    }

    @Override
    public String toString() {
        return getName();
    }
}
