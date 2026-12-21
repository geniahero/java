package com.epam.textparser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class AppTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    @Test
    public void runShouldWriteResultFile() throws IOException {
        File input = folder.newFile("in.txt");
        Files.write(input.toPath(), "an egg".getBytes(StandardCharsets.UTF_8));
        File output = new File(folder.getRoot(), "out.txt");

        String message = App.run(input.getAbsolutePath(), output.getAbsolutePath());

        assertEquals("Words written: 2, result file: " + output.getAbsolutePath(), message);
        assertEquals("egg an", new String(Files.readAllBytes(output.toPath()), StandardCharsets.UTF_8));
    }

    @Test
    public void runShouldReportMissingFile() {
        assertTrue(App.run("data/missing.txt", "data/out-missing.txt").startsWith("Error:"));
    }

    @Test
    public void mainShouldRunWithDefaultFiles() {
        App.main(new String[0]);
    }

    @Test
    public void mainShouldAcceptPathsFromArguments() throws IOException {
        File input = folder.newFile("in2.txt");
        Files.write(input.toPath(), "an egg".getBytes(StandardCharsets.UTF_8));
        File output = new File(folder.getRoot(), "out2.txt");

        App.main(new String[] {input.getAbsolutePath(), output.getAbsolutePath()});

        assertTrue(output.exists());
    }

    @Test
    public void appShouldBeInstantiable() {
        assertNotNull(new App());
    }
}
