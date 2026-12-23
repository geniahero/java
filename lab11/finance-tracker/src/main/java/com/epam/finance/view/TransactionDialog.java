package com.epam.finance.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.finance.controller.FinanceController;
import com.epam.finance.controller.TransactionForm;
import com.epam.finance.exception.FinanceException;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;
import com.epam.finance.model.enums.TransactionType;

public class TransactionDialog extends JDialog {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(TransactionDialog.class);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final String INCOME_CARD = "income";
    private static final String EXPENSE_CARD = "expense";

    private final transient FinanceController controller;
    private final transient Transaction existing;

    private final JComboBox<TransactionType> typeBox = new JComboBox<>(TransactionType.values());
    private final JTextField dateField = new JTextField(14);
    private final JTextField amountField = new JTextField(14);
    private final JComboBox<Category> categoryBox = new JComboBox<>();
    private final JTextField descriptionField = new JTextField(26);
    private final JTextField sourceField = new JTextField(26);
    private final JComboBox<PaymentMethod> paymentBox = new JComboBox<>(PaymentMethod.values());
    private final CardLayout detailsLayout = new CardLayout();
    private final JPanel detailsPanel = new JPanel(detailsLayout);
    private final JLabel detailsLabel = new JLabel("Источник");
    private final JLabel errorLabel = new JLabel(" ");

    public TransactionDialog(Frame owner, FinanceController controller, Transaction existing) {
        super(owner, existing == null ? "Новая операция" : "Редактирование операции", true);
        this.controller = controller;
        this.existing = existing;
        buildUi();
        fillForm();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void buildUi() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(14, 14, 6, 14));
        detailsPanel.add(sourceField, INCOME_CARD);
        detailsPanel.add(paymentBox, EXPENSE_CARD);
        addRow(form, 0, new JLabel("Тип"), typeBox);
        addRow(form, 1, new JLabel("Дата (дд.мм.гггг)"), dateField);
        addRow(form, 2, new JLabel("Сумма"), amountField);
        addRow(form, 3, new JLabel("Категория"), categoryBox);
        addRow(form, 4, new JLabel("Описание"), descriptionField);
        addRow(form, 5, detailsLabel, detailsPanel);

        errorLabel.setForeground(new Color(0xC6, 0x28, 0x28));
        errorLabel.setBorder(BorderFactory.createEmptyBorder(4, 14, 0, 14));

        JButton saveButton = new JButton("Сохранить");
        saveButton.addActionListener(e -> submit());
        JButton cancelButton = new JButton("Отмена");
        cancelButton.addActionListener(e -> dispose());
        JPanel buttons = new JPanel();
        buttons.add(saveButton);
        buttons.add(cancelButton);

        JPanel south = new JPanel(new BorderLayout());
        south.add(errorLabel, BorderLayout.NORTH);
        south.add(buttons, BorderLayout.SOUTH);

        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(south, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(saveButton);
        typeBox.addActionListener(e -> onTypeChanged());
    }

    private void addRow(JPanel panel, int row, JComponent label, JComponent field) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.WEST;
        labelConstraints.insets = new Insets(4, 0, 4, 12);
        panel.add(label, labelConstraints);
        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.weightx = 1;
        fieldConstraints.insets = new Insets(4, 0, 4, 0);
        panel.add(field, fieldConstraints);
    }

    private void onTypeChanged() {
        TransactionType type = (TransactionType) typeBox.getSelectedItem();
        categoryBox.removeAllItems();
        for (Category category : controller.getCategories(type)) {
            categoryBox.addItem(category);
        }
        boolean income = type == TransactionType.INCOME;
        detailsLayout.show(detailsPanel, income ? INCOME_CARD : EXPENSE_CARD);
        detailsLabel.setText(income ? "Источник" : "Способ оплаты");
    }

    private void fillForm() {
        if (existing == null) {
            typeBox.setSelectedItem(TransactionType.EXPENSE);
            onTypeChanged();
            dateField.setText(LocalDate.now().format(DATE_FORMAT));
            return;
        }
        typeBox.setSelectedItem(existing.getType());
        onTypeChanged();
        categoryBox.setSelectedItem(existing.getCategory());
        dateField.setText(existing.getDate().format(DATE_FORMAT));
        amountField.setText(existing.getAmount().toPlainString());
        descriptionField.setText(existing.getDescription());
        if (existing.getType() == TransactionType.INCOME) {
            sourceField.setText(existing.getExtraValue());
        } else {
            try {
                paymentBox.setSelectedItem(PaymentMethod.valueOf(existing.getExtraValue()));
            } catch (IllegalArgumentException e) {
                LOGGER.warn("Transaction {} has unknown payment method '{}'", existing.getId(),
                        existing.getExtraValue());
            }
        }
    }

    private void submit() {
        TransactionType type = (TransactionType) typeBox.getSelectedItem();
        String extra = type == TransactionType.INCOME
                ? sourceField.getText()
                : ((PaymentMethod) paymentBox.getSelectedItem()).name();
        TransactionForm form = new TransactionForm(type, dateField.getText(), amountField.getText(),
                (Category) categoryBox.getSelectedItem(), descriptionField.getText(), extra);
        try {
            if (existing == null) {
                controller.addTransaction(form);
            } else {
                controller.updateTransaction(existing.getId(), form);
            }
            dispose();
        } catch (FinanceException e) {
            LOGGER.warn("Form rejected: {}", e.getMessage());
            errorLabel.setText(e.getMessage());
            pack();
        } catch (RuntimeException e) {
            LOGGER.error("Unexpected error while saving the transaction", e);
            errorLabel.setText("Непредвиденная ошибка. Подробности в файле журнала.");
        }
    }

    public void showDialog() {
        pack();
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }
}
