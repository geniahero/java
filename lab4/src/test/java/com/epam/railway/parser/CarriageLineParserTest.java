package com.epam.railway.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.epam.railway.entity.enums.CarriageType;

public class CarriageLineParserTest {

    private final CarriageLineParser parser = new CarriageLineParser();

    @Test
    public void shouldParseAllFields() {
        CarriageParameters p = parser.parse("COUPE; 1 ;ТВЗ;2015;50.0;160;36;20;15;true");

        assertEquals(CarriageType.COUPE, p.getType());
        assertEquals(1, p.getId());
        assertEquals("ТВЗ", p.getManufacturer());
        assertEquals(2015, p.getYear());
        assertEquals(50.0, p.getTareWeight(), 0.0001);
        assertEquals(160, p.getMaxSpeed());
        assertEquals(36, p.getCapacity());
        assertEquals(20, p.getPassengers());
        assertEquals(15, p.getLuggage());
        assertTrue(p.isExtraFeature());
    }

    @Test
    public void shouldParseFalseFlag() {
        assertFalse(parser.parse("LUXURY;2;Siemens;2020;60.0;200;18;10;5;false").isExtraFeature());
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowForUnknownType() {
        parser.parse("BUS;1;ТВЗ;2015;50.0;160;36;20;15;true");
    }
}
