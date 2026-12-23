package com.epam.finance.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.finance.controller.FinanceController;
import com.epam.finance.exception.FinanceException;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.TransactionType;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(MainFrame.class);
    private static final Color INCOME_COLOR = new Color(0x2E, 0x7D, 0x32);
    private static final Color EXPENSE_COLOR = new Color(0xC6, 0x28, 0x28);

    private final transient FinanceController controller;
    private final TransactionTableModel tableModel = new TransactionTableModel();
    private final JTable table = new JTable(tableModel);
    private final JComboBox<String> typeFilter = new JComboBox<>(new String[] {"Все операции", "Доходы", "Расходы"});
    private final JTextField searchField = new JTextField(16);
    private final JLabel statusLabel = new JLabel(" ");

    public MainFrame(FinanceController controller) {
        super("Личные финансы");
        this.controller = controller;
        buildUi();
        controller.addListener(() -> SwingUtilities.invokeLater(this::refresh));
        refresh();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void buildUi() {
        JButton addButton = new JButton("Добавить");
        addButton.addActionListener(e -> safely(() -> openDialog(null)));
        JButton editButton = new JButton("Изменить");
        editButton.addActionListener(e -> safely(this::editSelected));
        JButton deleteButton = new JButton("Удалить");
        deleteButton.addActionListener(e -> safely(this::deleteSelected));
        JButton reportButton = new JButton("Отчеты");
        reportButton.addActionListener(e -> safely(() -> new ReportDialog(this, controller).showDialog()));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(reportButton);
        toolbar.add(new JLabel("   Показать:"));
        toolbar.add(typeFilter);
        toolbar.add(new JLabel("Поиск:"));
        toolbar.add(searchField);

        typeFilter.addActionListener(e -> refresh());
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refresh();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refresh();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refresh();
            }
        });

        configureTable();
        statusLabel.setBorder(BorderFactory.createEmptyBorder(6, 10, 8, 10));

        getContentPane().add(toolbar, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
        getContentPane().add(statusLabel, BorderLayout.SOUTH);
        setPreferredSize(new Dimension(980, 520));
        pack();
        setLocationRelativeTo(null);
    }

    private void configureTable() {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);
        table.getColumnModel().getColumn(0).setPreferredWidth(90);
        table.getColumnModel().getColumn(1).setPreferredWidth(70);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(TransactionTableModel.AMOUNT_COLUMN).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setPreferredWidth(300);
        table.getColumnModel().getColumn(5).setPreferredWidth(160);
        table.getColumnModel().getColumn(TransactionTableModel.AMOUNT_COLUMN)
                .setCellRenderer(new AmountCellRenderer());
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    safely(MainFrame.this::editSelected);
                }
            }
        });
        table.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke("DELETE"), "deleteRow");
        table.getActionMap().put("deleteRow", new AbstractAction() {
            private static final long serialVersionUID = 1L;

            @Override
            public void actionPerformed(ActionEvent e) {
                safely(MainFrame.this::deleteSelected);
            }
        });
    }

    private TransactionType selectedType() {
        switch (typeFilter.getSelectedIndex()) {
            case 1:
                return TransactionType.INCOME;
            case 2:
                return TransactionType.EXPENSE;
            default:
                return null;
        }
    }

    private void refresh() {
        tableModel.setRows(controller.getTransactions(selectedType(), searchField.getText()));
        statusLabel.setText(String.format("Баланс: %s     Доходы: %s     Расходы: %s     Показано записей: %d",
                TransactionTableModel.formatMoney(controller.getBalance()),
                TransactionTableModel.formatMoney(controller.getTotalIncome()),
                TransactionTableModel.formatMoney(controller.getTotalExpense()),
                tableModel.getRowCount()));
    }

    private Transaction selectedTransaction() {
        int row = table.getSelectedRow();
        return row < 0 ? null : tableModel.getTransactionAt(row);
    }

    private void openDialog(Transaction existing) {
        new TransactionDialog(this, controller, existing).showDialog();
    }

    private void editSelected() {
        Transaction transaction = selectedTransaction();
        if (transaction == null) {
            showInfo("Выберите операцию в таблице");
            return;
        }
        openDialog(transaction);
    }

    private void deleteSelected() {
        Transaction transaction = selectedTransaction();
        if (transaction == null) {
            showInfo("Выберите операцию в таблице");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Удалить операцию «" + transaction.getDescription()
                + "» на сумму " + TransactionTableModel.formatMoney(transaction.getAmount()) + "?",
                "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            controller.deleteTransaction(transaction.getId());
        }
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Личные финансы", JOptionPane.INFORMATION_MESSAGE);
    }

    private void safely(Runnable action) {
        try {
            action.run();
        } catch (FinanceException e) {
            LOGGER.warn("Action failed: {}", e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            LOGGER.error("Unexpected error", e);
            JOptionPane.showMessageDialog(this, "Непредвиденная ошибка. Подробности в файле журнала.",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Суммы доходов зеленые, расходов красные, выравнивание по правому краю. */
    private class AmountCellRenderer extends DefaultTableCellRenderer {

        private static final long serialVersionUID = 1L;

        AmountCellRenderer() {
            setHorizontalAlignment(SwingConstants.RIGHT);
        }

        @Override
        public Component getTableCellRendererComponent(JTable jTable, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            Component component = super.getTableCellRendererComponent(jTable, value, isSelected, hasFocus,
                    row, column);
            if (!isSelected) {
                boolean income = tableModel.getTransactionAt(row).getType() == TransactionType.INCOME;
                component.setForeground(income ? INCOME_COLOR : EXPENSE_COLOR);
            }
            return component;
        }
    }
}
