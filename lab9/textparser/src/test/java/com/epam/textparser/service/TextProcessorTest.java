package com.epam.textparser.service;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.epam.textparser.entity.Word;
import com.epam.textparser.exception.TextProcessingException;
import com.epam.textparser.parser.TextParser;
import com.epam.textparser.reader.TextFileReader;
import com.epam.textparser.writer.TextFileWriter;

public class TextProcessorTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    private String readFile(File file) throws IOException {
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    }

    @Test
    public void shouldReadProcessAndWriteFile() throws IOException, TextProcessingException {
        File input = folder.newFile("in.txt");
        Files.write(input.toPath(), "\tApple and   orange.\n\tEgg\tis an item!\n".getBytes(StandardCharsets.UTF_8));
        File output = new File(folder.getRoot(), "result/out.txt");

        List<Word> words = new TextProcessor().process(input.getAbsolutePath(), output.getAbsolutePath());

        assertEquals(7, words.size());
        assertEquals("Egg an and Apple orange is item", readFile(output));
    }

    @Test
    public void shouldWorkWithInjectedParts() throws IOException, TextProcessingException {
        File input = folder.newFile("in.txt");
        Files.write(input.toPath(), "an egg".getBytes(StandardCharsets.UTF_8));
        File output = new File(folder.getRoot(), "out.txt");

        TextProcessor processor = new TextProcessor(new TextFileReader(), new TextFileWriter(),
                new TextParser(), new WordService());
        processor.process(input.getAbsolutePath(), output.getAbsolutePath());

        assertEquals("egg an", readFile(output));
    }

    @Test
    public void shouldWriteEmptyFileWhenNoVowelWords() throws IOException, TextProcessingException {
        File input = folder.newFile("in.txt");
        Files.write(input.toPath(), "book cat".getBytes(StandardCharsets.UTF_8));
        File output = new File(folder.getRoot(), "out.txt");

        new TextProcessor().process(input.getAbsolutePath(), output.getAbsolutePath());

        assertEquals("", readFile(output));
    }

    @Test(expected = TextProcessingException.class)
    public void shouldFailWhenInputIsMissing() throws TextProcessingException {
        new TextProcessor().process(new File(folder.getRoot(), "missing.txt").getAbsolutePath(),
                new File(folder.getRoot(), "out.txt").getAbsolutePath());
    }
}
