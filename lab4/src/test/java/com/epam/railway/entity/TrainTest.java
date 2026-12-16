package com.epam.railway.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class TrainTest {

    private Train train;
    private CoupeCarriage coupe;

    @Before
    public void setUp() {
        train = new Train("Express");
        coupe = new CoupeCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
    }

    @Test
    public void newTrainShouldBeEmpty() {
        assertEquals("Express", train.getName());
        assertTrue(train.getCarriages().isEmpty());
    }

    @Test
    public void addAndRemoveShouldChangeCarriages() {
        train.addCarriage(coupe);
        assertEquals(1, train.getCarriages().size());
        assertTrue(train.removeCarriage(coupe));
        assertFalse(train.removeCarriage(coupe));
        assertTrue(train.getCarriages().isEmpty());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void carriagesListShouldBeUnmodifiable() {
        train.getCarriages().add(coupe);
    }

    @Test
    public void equalsAndHashCodeShouldWork() {
        Train same = new Train("Express");
        assertTrue(train.equals(train));
        assertEquals(train, same);
        assertEquals(train.hashCode(), same.hashCode());

        same.addCarriage(coupe);
        assertNotEquals(train, same);
        assertNotEquals(train, new Train("Other"));
        assertFalse(train.equals(null));
        assertFalse(train.equals("string"));
    }

    @Test
    public void toStringShouldContainNameAndCarriages() {
        train.addCarriage(coupe);
        String text = train.toString();
        assertTrue(text.contains("name='Express'"));
        assertTrue(text.contains("CoupeCarriage"));
    }
}
