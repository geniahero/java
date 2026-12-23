package com.epam.finance;

import java.nio.file.Path;
import java.nio.file.Paths;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.finance.controller.FinanceController;
import com.epam.finance.exception.FinanceException;
import com.epam.finance.repository.CsvTransactionRepository;
import com.epam.finance.service.FinanceService;
import com.epam.finance.view.MainFrame;

public class App {

    private static final Logger LOGGER = LogManager.getLogger(App.class);
    private static final String DEFAULT_DATA_FILE = "java/lab11/finance-tracker/data/transactions.csv";

    public static void main(String[] args) {
        Path dataFile = Paths.get(System.getProperty("finance.data", DEFAULT_DATA_FILE));
        LOGGER.info("Starting Finance Tracker, data file: {}", dataFile.toAbsolutePath());
        FinanceController controller = new FinanceController(new FinanceService(new CsvTransactionRepository(dataFile)));
        try {
            controller.start();
        } catch (FinanceException e) {
            LOGGER.error("Cannot load data: {}", e.getMessage());
            JOptionPane.showMessageDialog(null, e.getMessage(), "Личные финансы", JOptionPane.ERROR_MESSAGE);
            return;
        }
        SwingUtilities.invokeLater(() -> {
            setSystemLookAndFeel();
            new MainFrame(controller).setVisible(true);
        });
    }

    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            LOGGER.warn("System look and feel is not available, using the default one: {}", e.getMessage());
        }
    }
}
