package com.epam.pharmacy.drug;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

public class OintmentTest {

    private Ointment ointment;

    @Before
    public void setUp() {
        ointment = new Ointment("Hydrocortisone", LocalDate.of(2028, 6, 1), 1, 50, 30, 0.02);
    }

    @Test
    public void shouldCalculateAmount() {
        assertEquals(2.0, ointment.calculateAmount(100), 0.0001);
        assertEquals(0.02, ointment.getGramsPerSquareCm(), 0.0001);
    }

    @Test
    public void applyShouldDecreaseMass() {
        assertEquals(2.0, ointment.apply(100), 0.0001);
        assertEquals(28.0, ointment.getMassGrams(), 0.0001);
    }

    @Test(expected = IllegalStateException.class)
    public void applyShouldFailWhenNotEnoughOintment() {
        ointment.apply(5000);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nonPositiveAreaShouldFail() {
        ointment.calculateAmount(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveMass() {
        new Ointment("A", LocalDate.of(2028, 6, 1), 1, 50, 0, 0.02);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveConsumption() {
        new Ointment("A", LocalDate.of(2028, 6, 1), 1, 50, 30, 0);
    }
}
