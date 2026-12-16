package com.epam.wordcount.service;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TimeConverterTest {

    private final TimeConverter converter = new TimeConverter();

    @Test
    public void midnightShouldBecomeZeroHour() {
        assertEquals("00:00:00", converter.convert("12:00:00AM"));
        assertEquals("00:30", converter.convert("12:30 AM"));
    }

    @Test
    public void noonShouldStayTwelve() {
        assertEquals("12:00:00", converter.convert("12:00:00PM"));
        assertEquals("12:30", converter.convert("12:30 pm"));
    }

    @Test
    public void morningHoursShouldStayTheSame() {
        assertEquals("01:05", converter.convert("1:05 AM"));
        assertEquals("09:15:30", converter.convert("09:15:30AM"));
        assertEquals("11:59:59", converter.convert("11:59:59 am"));
    }

    @Test
    public void afternoonHoursShouldGetTwelveMore() {
        assertEquals("19:05:45", converter.convert("07:05:45PM"));
        assertEquals("13:00", converter.convert("1:00 PM"));
        assertEquals("23:59:59", converter.convert("11:59:59 PM"));
    }

    @Test
    public void shouldIgnoreSpacesAroundAndMixedCase() {
        assertEquals("19:05", converter.convert("  7:05 Pm  "));
    }

    @Test
    public void lambdaShouldBeUsableDirectly() {
        assertEquals("15:00", TimeConverter.TO_24_HOUR.apply("3:00 PM"));
    }

    private void assertRejected(String value) {
        try {
            converter.convert(value);
            throw new AssertionError("Expected IllegalArgumentException for: " + value);
        } catch (IllegalArgumentException expected) {
            // ожидаемое поведение
        }
    }

    @Test
    public void shouldRejectWrongHours() {
        assertRejected("13:00 PM");
        assertRejected("00:30 AM");
        assertRejected("24:00 AM");
    }

    @Test
    public void shouldRejectWrongMinutesAndSeconds() {
        assertRejected("7:60 PM");
        assertRejected("7:05:61 PM");
        assertRejected("7:5 PM");
    }

    @Test
    public void shouldRejectWrongFormat() {
        assertRejected("7 PM");
        assertRejected("07:05:45");
        assertRejected("07:05:45 XM");
        assertRejected("abc");
        assertRejected("");
        assertRejected("   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNull() {
        converter.convert(null);
    }
}
