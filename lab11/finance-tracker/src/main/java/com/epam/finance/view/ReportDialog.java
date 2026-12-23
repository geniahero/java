package com.epam.finance.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.math.BigDecimal;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.epam.finance.controller.FinanceController;
import com.epam.finance.model.report.ReportStrategy;

public class ReportDialog extends JDialog {

    private static final long serialVersionUID = 1L;

    private final transient FinanceController controller;
    private final JComboBox<ReportStrategy> strategyBox = new JComboBox<>();
    private final DefaultTableModel tableModel = new DefaultTableModel(new Object[] {"Группа", "Сумма"}, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public ReportDialog(Frame owner, FinanceController controller) {
        super(owner, "Отчеты", true);
        this.controller = controller;
        buildUi();
        reload();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void buildUi() {
        for (ReportStrategy strategy : controller.getReportStrategies()) {
            strategyBox.addItem(strategy);
        }
        strategyBox.addActionListener(e -> reload());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Отчет:"));
        top.add(strategyBox);

        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(420, 240));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

        JButton closeButton = new JButton("Закрыть");
        closeButton.addActionListener(e -> dispose());
        JPanel bottom = new JPanel();
        bottom.add(closeButton);

        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(bottom, BorderLayout.SOUTH);
    }

    private void reload() {
        ReportStrategy strategy = (ReportStrategy) strategyBox.getSelectedItem();
        tableModel.setRowCount(0);
        if (strategy == null) {
            return;
        }
        for (Map.Entry<String, BigDecimal> entry : controller.buildReport(strategy).entrySet()) {
            tableModel.addRow(new Object[] {entry.getKey(), TransactionTableModel.formatMoney(entry.getValue())});
        }
    }

    public void showDialog() {
        pack();
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }
}
