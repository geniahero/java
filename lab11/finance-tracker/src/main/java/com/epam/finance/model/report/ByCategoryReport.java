package com.epam.finance.model.report;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.TransactionType;

public class ByCategoryReport implements ReportStrategy {

    @Override
    public String getName() {
        return "Расходы по категориям";
    }

    @Override
    public Map<String, BigDecimal> build(List<Transaction> transactions) {
        Map<String, BigDecimal> sums = new HashMap<>();
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.EXPENSE) {
                sums.merge(transaction.getCategory().getDisplayName(), transaction.getAmount(), BigDecimal::add);
            }
        }
        Map<String, BigDecimal> sorted = new LinkedHashMap<>();
        sums.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry -> sorted.put(entry.getKey(), entry.getValue()));
        return sorted;
    }

    @Override
    public String toString() {
        return getName();
    }
}
