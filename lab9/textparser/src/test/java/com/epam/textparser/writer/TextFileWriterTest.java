package com.epam.textparser.writer;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.epam.textparser.exception.TextProcessingException;

public class TextFileWriterTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    @Test
    public void shouldWriteTextAndCreateFolders() throws IOException, TextProcessingException {
        File file = new File(folder.getRoot(), "a/b/out.txt");
        new TextFileWriter().write(file.getAbsolutePath(), "Класс one");
        assertEquals("Класс one", new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8));
    }

    @Test
    public void shouldWriteToFileWithoutParentFolder() throws IOException, TextProcessingException {
        File file = new File("textparser-writer-test.tmp");
        try {
            new TextFileWriter().write(file.getName(), "data");
            assertEquals("data", new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8));
        } finally {
            Files.deleteIfExists(file.toPath());
        }
    }

    @Test(expected = TextProcessingException.class)
    public void shouldThrowWhenPathIsNotWritable() throws IOException, TextProcessingException {
        File blocker = folder.newFile("blocker");
        new TextFileWriter().write(new File(blocker, "out.txt").getAbsolutePath(), "data");
    }
}
