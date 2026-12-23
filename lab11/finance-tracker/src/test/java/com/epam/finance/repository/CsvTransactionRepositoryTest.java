package com.epam.finance.repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.epam.finance.exception.StorageException;
import com.epam.finance.model.Expense;
import com.epam.finance.model.Income;
import com.epam.finance.model.Transaction;
import com.epam.finance.model.enums.Category;
import com.epam.finance.model.enums.PaymentMethod;

public class CsvTransactionRepositoryTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    private Path file() {
        return new File(folder.getRoot(), "data/tx.csv").toPath();
    }

    private List<Transaction> sample() {
        return Arrays.asList(
                new Income(1, LocalDate.of(2026, 10, 5), new BigDecimal("2500.00"), Category.SALARY,
                        "Зарплата, октябрь", "Работодатель"),
                new Expense(2, LocalDate.of(2026, 10, 6), new BigDecimal("320.40"), Category.FOOD,
                        "Сказал \"купи\" хлеб", PaymentMethod.CARD));
    }

    @Test
    public void saveThenLoadRoundTrip() {
        CsvTransactionRepository repo = new CsvTransactionRepository(file());
        repo.saveAll(sample());
        List<Transaction> loaded = new CsvTransactionRepository(file()).loadAll();
        assertEquals(2, loaded.size());
        assertEquals("Зарплата, октябрь", loaded.get(0).getDescription());
        assertEquals("Сказал \"купи\" хлеб", loaded.get(1).getDescription());
        assertEquals(new BigDecimal("320.40"), loaded.get(1).getAmount());
        assertEquals("CARD", loaded.get(1).getExtraValue());
    }

    @Test
    public void missingFileGivesEmptyList() {
        assertTrue(new CsvTransactionRepository(file()).loadAll().isEmpty());
    }

    @Test
    public void corruptLinesAreSkipped() throws Exception {
        Files.createDirectories(file().getParent());
        List<String> lines = new ArrayList<>(Arrays.asList(
                "type,id,date,amount,category,description,extra",
                "INCOME,1,2026-10-05,100,SALARY,ok,Работа",
                "garbage",
                "EXPENSE,2,2026-13-40,5,FOOD,bad date,CASH",
                "EXPENSE,3,2026-10-06,-5,FOOD,negative,CASH",
                "EXPENSE,4,2026-10-06,5,SALARY,wrong category,CASH",
                "EXPENSE,5,2026-10-06,5,FOOD,\"open quote,CASH",
                "",
                "EXPENSE,6,2026-10-07,7,FOOD,good,CASH"));
        Files.write(file(), lines, StandardCharsets.UTF_8);
        List<Transaction> loaded = new CsvTransactionRepository(file()).loadAll();
        assertEquals(2, loaded.size());
        assertEquals(1, loaded.get(0).getId());
        assertEquals(6, loaded.get(1).getId());
    }

    @Test
    public void fileWithBomIsRead() throws Exception {
        Files.createDirectories(file().getParent());
        Files.write(file(), Arrays.asList("\uFEFFtype,id,date,amount,category,description,extra",
                "INCOME,1,2026-10-05,100,SALARY,ok,Работа"), StandardCharsets.UTF_8);
        assertEquals(1, new CsvTransactionRepository(file()).loadAll().size());
    }

    @Test
    public void saveCreatesDirectoriesAndLeavesNoTempFile() {
        new CsvTransactionRepository(file()).saveAll(sample());
        assertTrue(Files.exists(file()));
        assertFalse(Files.exists(file().resolveSibling("tx.csv.tmp")));
    }

    @Test
    public void readingADirectoryFailsWithStorageException() throws Exception {
        Path dir = folder.newFolder("asdir").toPath();
        assertThrows(StorageException.class, () -> new CsvTransactionRepository(dir).loadAll());
    }

    @Test
    public void savingOverADirectoryFailsWithStorageException() throws Exception {
        Path dir = folder.newFolder("target").toPath();
        Files.write(dir.resolve("inside.txt"), Arrays.asList("x"), StandardCharsets.UTF_8);
        assertThrows(StorageException.class, () -> new CsvTransactionRepository(dir).saveAll(sample()));
    }
}
