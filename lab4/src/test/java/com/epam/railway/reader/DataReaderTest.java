package com.epam.railway.reader;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.epam.railway.exception.RailwayException;

public class DataReaderTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    @Test
    public void shouldReadAllLines() throws IOException, RailwayException {
        File file = folder.newFile("data.txt");
        Files.write(file.toPath(), Arrays.asList("first", "ТВЗ", "third"), StandardCharsets.UTF_8);

        List<String> lines = new DataReader().readLines(file.getAbsolutePath());

        assertEquals(Arrays.asList("first", "ТВЗ", "third"), lines);
    }

    @Test(expected = RailwayException.class)
    public void shouldThrowWhenFileDoesNotExist() throws RailwayException {
        new DataReader().readLines(new File(folder.getRoot(), "missing.txt").getAbsolutePath());
    }
}
