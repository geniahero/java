package com.epam.finance.repository;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.finance.exception.StorageException;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.TransactionData;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.TransactionType;
import com.epam.finance.model.factory.TransactionFactory;

public class CsvTransactionRepository implements TransactionRepository {

    private static final Logger LOGGER = LogManager.getLogger(CsvTransactionRepository.class);
    private static final String HEADER = "type,id,date,amount,category,description,extra";
    private static final String HEADER_START = "type,";
    private static final String BOM = "\uFEFF";
    private static final int FIELDS_COUNT = 7;

    private final Path file;

    public CsvTransactionRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Transaction> loadAll() {
        if (!Files.exists(file)) {
            LOGGER.info("Data file {} not found, starting with an empty list", file);
            return new ArrayList<>();
        }
        List<String> lines;
        try {
            lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOGGER.error("Cannot read data file {}", file, e);
            throw new StorageException("Не удалось прочитать файл данных: " + file, e);
        }
        List<Transaction> result = new ArrayList<>();
        int skipped = 0;
        for (int i = 0; i < lines.size(); i++) {
            String line = i == 0 && lines.get(i).startsWith(BOM) ? lines.get(i).substring(1) : lines.get(i);
            if (line.trim().isEmpty() || (i == 0 && line.startsWith(HEADER_START))) {
                continue;
            }
            try {
                result.add(parse(line));
            } catch (RuntimeException e) {
                skipped++;
                LOGGER.warn("Line {} of {} skipped: {} [{}]", i + 1, file, e.getMessage(), line);
            }
        }
        LOGGER.info("Loaded {} transactions from {} ({} corrupt lines skipped)", result.size(), file, skipped);
        return result;
    }

    private Transaction parse(String line) {
        List<String> fields = CsvCodec.decodeLine(line);
        if (fields.size() != FIELDS_COUNT) {
            throw new StorageException("Expected " + FIELDS_COUNT + " fields but was " + fields.size());
        }
        TransactionType type = TransactionType.valueOf(fields.get(0).trim());
        TransactionData data = new TransactionData(
                Long.parseLong(fields.get(1).trim()),
                LocalDate.parse(fields.get(2).trim()),
                new BigDecimal(fields.get(3).trim()),
                Category.valueOf(fields.get(4).trim()),
                fields.get(5),
                fields.get(6));
        Transaction transaction = TransactionFactory.forType(type).create(data);
        transaction.validate();
        return transaction;
    }

    @Override
    public void saveAll(List<Transaction> transactions) {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (Transaction transaction : transactions) {
            lines.add(CsvCodec.encodeLine(transaction.toCsvFields()));
        }
        try {
            Path parent = file.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Path temp = file.resolveSibling(file.getFileName() + ".tmp");
            Files.write(temp, lines, StandardCharsets.UTF_8);
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            LOGGER.debug("Saved {} transactions to {}", transactions.size(), file);
        } catch (IOException e) {
            LOGGER.error("Cannot write data file {}", file, e);
            throw new StorageException("Не удалось сохранить файл данных: " + file, e);
        }
    }
}
