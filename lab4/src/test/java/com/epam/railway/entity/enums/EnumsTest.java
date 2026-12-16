package com.epam.railway.entity.enums;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class EnumsTest {

    @Test
    public void comfortLevelWeightsShouldGrowWithComfort() {
        assertEquals(1, ComfortLevel.LOW.getWeight());
        assertEquals(2, ComfortLevel.MEDIUM.getWeight());
        assertEquals(3, ComfortLevel.HIGH.getWeight());
        assertEquals(4, ComfortLevel.LUXURY.getWeight());
    }

    @Test
    public void carriageTypeShouldBeFoundIgnoringCaseAndSpaces() {
        assertEquals(CarriageType.COUPE, CarriageType.fromString("coupe").get());
        assertEquals(CarriageType.PLATZKART, CarriageType.fromString(" PLATZKART ").get());
        assertEquals(CarriageType.LUXURY, CarriageType.fromString("Luxury").get());
    }

    @Test
    public void carriageTypeShouldBeEmptyForUnknownOrNull() {
        assertFalse(CarriageType.fromString("BUS").isPresent());
        assertFalse(CarriageType.fromString("").isPresent());
        assertFalse(CarriageType.fromString(null).isPresent());
        assertTrue(CarriageType.values().length == 3);
    }
}
