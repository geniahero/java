package com.epam.railway.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class RollingStockTest {

    private CoupeCarriage carriage;

    @Before
    public void setUp() {
        carriage = new CoupeCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
    }

    private CoupeCarriage copy() {
        return new CoupeCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
    }

    @Test
    public void gettersShouldReturnConstructorValues() {
        assertEquals(1, carriage.getId());
        assertEquals("TVZ", carriage.getManufacturer());
        assertEquals(2015, carriage.getYearOfManufacture());
        assertEquals(50.0, carriage.getTareWeight(), 0.0001);
        assertEquals(160, carriage.getMaxSpeed());
    }

    @Test
    public void settersShouldChangeValues() {
        carriage.setId(5);
        carriage.setManufacturer("Siemens");
        carriage.setYearOfManufacture(2020);
        carriage.setTareWeight(60.5);
        carriage.setMaxSpeed(200);
        assertEquals(5, carriage.getId());
        assertEquals("Siemens", carriage.getManufacturer());
        assertEquals(2020, carriage.getYearOfManufacture());
        assertEquals(60.5, carriage.getTareWeight(), 0.0001);
        assertEquals(200, carriage.getMaxSpeed());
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
        assertNotEquals(carriage, new LuxuryCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true));
    }

    @Test
    public void equalsShouldBeFalseWhenAnyFieldDiffers() {
        CoupeCarriage other = copy();
        other.setId(2);
        assertNotEquals(carriage, other);

        other = copy();
        other.setYearOfManufacture(2000);
        assertNotEquals(carriage, other);

        other = copy();
        other.setTareWeight(10.0);
        assertNotEquals(carriage, other);

        other = copy();
        other.setMaxSpeed(100);
        assertNotEquals(carriage, other);

        other = copy();
        other.setManufacturer("Other");
        assertNotEquals(carriage, other);
    }

    @Test
    public void toStringShouldContainClassNameAndFields() {
        String text = carriage.toString();
        assertTrue(text.startsWith("CoupeCarriage{"));
        assertTrue(text.contains("id=1"));
        assertTrue(text.contains("manufacturer='TVZ'"));
        assertTrue(text.contains("capacity=36"));
        assertTrue(text.contains("hasConditioner=true"));
    }
}
