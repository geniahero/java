package com.epam.finance.model.report;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.epam.finance.model.Transaction;

public interface ReportStrategy {

    String getName();

    Map<String, BigDecimal> build(List<Transaction> transactions);
}
