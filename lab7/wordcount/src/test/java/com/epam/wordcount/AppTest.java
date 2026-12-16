package com.epam.wordcount;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

public class AppTest {

    @Test
    public void runShouldGiveSameResultForBothWays() {
        List<String> results = App.run("data/text.txt", Arrays.asList("java", "lambda", "stream", "python", "kotlin"));

        assertEquals(2, results.size());
        assertTrue(results.get(0).endsWith("[java-3, lambda-3, stream-2, python-1, kotlin-0]"));
        assertTrue(results.get(1).endsWith("[java-3, lambda-3, stream-2, python-1, kotlin-0]"));
    }

    @Test
    public void runShouldReportMissingFile() {
        List<String> results = App.run("data/missing.txt", Arrays.asList("java"));

        assertEquals(1, results.size());
        assertTrue(results.get(0).startsWith("Error:"));
    }

    @Test
    public void factorialsShouldBeCalculatedAndNegativeReported() {
        List<String> results = App.factorials(Arrays.asList(0, 5, 25, -3));

        assertEquals(4, results.size());
        assertEquals("0! = 1", results.get(0));
        assertEquals("5! = 120", results.get(1));
        assertEquals("25! = 15511210043330985984000000", results.get(2));
        assertTrue(results.get(3).startsWith("-3! error:"));
    }

    @Test
    public void timesShouldBeConvertedAndWrongOnesReported() {
        List<String> results = App.times(Arrays.asList("12:00:00AM", "07:05:45PM", "13:00 PM"));

        assertEquals(3, results.size());
        assertEquals("12:00:00AM -> 00:00:00", results.get(0));
        assertEquals("07:05:45PM -> 19:05:45", results.get(1));
        assertTrue(results.get(2).startsWith("13:00 PM -> error:"));
    }

    @Test
    public void mainShouldRun() {
        App.main(new String[0]);
    }

    @Test
    public void appShouldBeInstantiable() {
        assertNotNull(new App());
    }
}
