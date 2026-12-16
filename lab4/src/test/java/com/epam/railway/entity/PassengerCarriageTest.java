package com.epam.railway.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.epam.railway.entity.enums.ComfortLevel;

public class PassengerCarriageTest {

    private PlatzkartCarriage carriage;

    @Before
    public void setUp() {
        carriage = new PlatzkartCarriage(3, "TVZ", 2012, 48.5, 140, 54, 48, 60, false);
    }

    private PlatzkartCarriage copy() {
        return new PlatzkartCarriage(3, "TVZ", 2012, 48.5, 140, 54, 48, 60, false);
    }

    @Test
    public void gettersShouldReturnConstructorValues() {
        assertEquals(54, carriage.getCapacity());
        assertEquals(48, carriage.getPassengers());
        assertEquals(60, carriage.getLuggage());
        assertEquals(ComfortLevel.MEDIUM, carriage.getComfortLevel());
    }

    @Test
    public void settersShouldChangeValues() {
        carriage.setCapacity(60);
        carriage.setPassengers(10);
        carriage.setLuggage(5);
        carriage.setComfortLevel(ComfortLevel.LOW);
        assertEquals(60, carriage.getCapacity());
        assertEquals(10, carriage.getPassengers());
        assertEquals(5, carriage.getLuggage());
        assertEquals(ComfortLevel.LOW, carriage.getComfortLevel());
    }

    @Test
    public void equalsShouldBeTrueForSameAndEqualObjects() {
        assertTrue(carriage.equals(carriage));
        assertTrue(carriage.equals(copy()));
        assertEquals(carriage.hashCode(), copy().hashCode());
    }

    @Test
    public void equalsShouldBeFalseForNullAndOtherClass() {
        assertFalse(carriage.equals(null));
        assertFalse(carriage.equals("string"));
    }

    @Test
    public void equalsShouldBeFalseWhenBaseFieldDiffers() {
        PlatzkartCarriage other = copy();
        other.setId(99);
        assertNotEquals(carriage, other);
    }

    @Test
    public void equalsShouldBeFalseWhenOwnFieldDiffers() {
        PlatzkartCarriage other = copy();
        other.setPassengers(1);
        assertNotEquals(carriage, other);

        other = copy();
        other.setLuggage(1);
        assertNotEquals(carriage, other);

        other = copy();
        other.setComfortLevel(ComfortLevel.LOW);
        assertNotEquals(carriage, other);
    }

    @Test
    public void toStringShouldContainOwnFields() {
        String text = carriage.toString();
        assertTrue(text.contains("passengers=48"));
        assertTrue(text.contains("luggage=60"));
        assertTrue(text.contains("comfortLevel=MEDIUM"));
    }
}
