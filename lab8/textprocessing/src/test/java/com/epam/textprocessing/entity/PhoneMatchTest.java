package com.epam.textprocessing.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PhoneMatchTest {

    private final PhoneMatch match = new PhoneMatch("HELLO", 4);

    @Test
    public void gettersShouldReturnValues() {
        assertEquals("HELLO", match.getWord());
        assertEquals(4, match.getIndex());
        assertEquals(5, match.getLength());
    }

    @Test
    public void equalsAndHashCodeShouldWork() {
        assertTrue(match.equals(match));
        assertEquals(match, new PhoneMatch("HELLO", 4));
        assertEquals(match.hashCode(), new PhoneMatch("HELLO", 4).hashCode());
        assertNotEquals(match, new PhoneMatch("HELLO", 5));
        assertNotEquals(match, new PhoneMatch("WORLD", 4));
        assertFalse(match.equals(null));
        assertFalse(match.equals("string"));
    }

    @Test
    public void toStringShouldContainFields() {
        assertEquals("PhoneMatch{word='HELLO', index=4}", match.toString());
    }
}
