package com.epam.textparser.reader;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.epam.textparser.exception.TextProcessingException;

public class TextFileReaderTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    @Test
    public void shouldReadTextInUtf8() throws IOException, TextProcessingException {
        File file = folder.newFile("in.txt");
        Files.write(file.toPath(), "\tКласс one\ntwo".getBytes(StandardCharsets.UTF_8));
        assertEquals("\tКласс one\ntwo", new TextFileReader().read(file.getAbsolutePath()));
    }

    @Test(expected = TextProcessingException.class)
    public void shouldThrowWhenFileIsMissing() throws TextProcessingException {
        new TextFileReader().read(new File(folder.getRoot(), "missing.txt").getAbsolutePath());
    }
}
