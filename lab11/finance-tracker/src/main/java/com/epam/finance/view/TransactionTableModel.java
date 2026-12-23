package com.epam.finance.view;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import com.epam.finance.model.Transaction;

public class TransactionTableModel extends AbstractTableModel {

    public static final int AMOUNT_COLUMN = 3;

    private static final long serialVersionUID = 1L;
    private static final String[] COLUMNS = {"Дата", "Тип", "Категория", "Сумма", "Описание",
        "Источник / способ оплаты"};
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private transient List<Transaction> rows = new ArrayList<>();

    public void setRows(List<Transaction> newRows) {
        rows = new ArrayList<>(newRows);
        fireTableDataChanged();
    }

    public Transaction getTransactionAt(int row) {
        return rows.get(row);
    }

    @Override
    public int getRowCount() {
        return rows.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNS[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Transaction transaction = rows.get(row);
        switch (column) {
            case 0:
                return transaction.getDate().format(DATE_FORMAT);
            case 1:
                return transaction.getType().getDisplayName();
            case 2:
                return transaction.getCategory().getDisplayName();
            case AMOUNT_COLUMN:
                return formatSigned(transaction.getSignedAmount());
            case 4:
                return transaction.getDescription();
            default:
                return transaction.getDetails();
        }
    }

    public static String formatMoney(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    public static String formatSigned(BigDecimal amount) {
        String text = formatMoney(amount);
        return amount.signum() > 0 ? "+" + text : text;
    }
}
