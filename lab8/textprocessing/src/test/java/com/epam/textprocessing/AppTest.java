package com.epam.textprocessing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.List;

import org.junit.Test;

public class AppTest {

    @Test
    public void runShouldGiveSameResultsForBothWays() {
        List<String> lines = App.run();

        assertEquals(8, lines.size());
        assertEquals("String, '(' ')': Java  is *fast*, and  popular.", lines.get(1));
        assertEquals("Stream, '(' ')': Java  is *fast*, and  popular.", lines.get(2));
        assertEquals("String, '*' '*': Java (a programming language) is , and (very) popular.", lines.get(3));
        assertEquals("Stream, '*' '*': Java (a programming language) is , and (very) popular.", lines.get(4));
        assertEquals("String: PhoneMatch{word='HELLO', index=4}", lines.get(6));
        assertEquals("Stream: PhoneMatch{word='HELLO', index=4}", lines.get(7));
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
