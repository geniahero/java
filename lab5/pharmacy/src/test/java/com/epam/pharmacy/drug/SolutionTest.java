package com.epam.pharmacy.drug;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

import com.epam.pharmacy.entity.ActiveSubstance;
import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class SolutionTest {

    private Solution solution;

    @Before
    public void setUp() {
        solution = new Solution("Saline", LocalDate.of(2027, 3, 1), 5, 500, 100);
        solution.addSubstance(new ActiveSubstance("Sodium chloride", 900, 1, SubstanceStatus.ALLOWED));
    }

    @Test
    public void shouldCalculateConcentration() {
        assertEquals(100, solution.getVolumeMl(), 0.0001);
        assertEquals(9.0, solution.getConcentration(), 0.0001);
    }

    @Test
    public void dilutionShouldDecreaseConcentration() {
        assertEquals(4.5, solution.dilute(100), 0.0001);
        assertEquals(200, solution.getVolumeMl(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nonPositiveWaterShouldFail() {
        solution.dilute(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveVolume() {
        new Solution("A", LocalDate.of(2027, 3, 1), 5, 500, 0);
    }
}
