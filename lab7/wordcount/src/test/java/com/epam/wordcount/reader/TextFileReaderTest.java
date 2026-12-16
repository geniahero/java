package com.epam.wordcount.reader;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.epam.wordcount.exception.WordCountException;

public class TextFileReaderTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    @Test
    public void shouldReadWholeTextInUtf8() throws IOException, WordCountException {
        File file = folder.newFile("text.txt");
        Files.write(file.toPath(), "Слово one\ntwo".getBytes(StandardCharsets.UTF_8));

        assertEquals("Слово one\ntwo", new TextFileReader().readText(file.getAbsolutePath()));
    }

    @Test(expected = WordCountException.class)
    public void shouldThrowWhenFileIsMissing() throws WordCountException {
        new TextFileReader().readText(new File(folder.getRoot(), "missing.txt").getAbsolutePath());
    }
}
