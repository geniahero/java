package com.epam.pharmacy.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class ActiveSubstanceTest {

    private ActiveSubstance substance;

    @Before
    public void setUp() {
        substance = new ActiveSubstance(" Aspirin ", 500, 2, SubstanceStatus.ALLOWED);
    }

    private ActiveSubstance copy() {
        return new ActiveSubstance("Aspirin", 500, 2, SubstanceStatus.ALLOWED);
    }

    @Test
    public void gettersShouldReturnValues() {
        assertEquals("Aspirin", substance.getName());
        assertEquals(500, substance.getAmountMg(), 0.0001);
        assertEquals(2, substance.getToxicityIndex());
        assertEquals(SubstanceStatus.ALLOWED, substance.getStatus());
    }

    @Test
    public void settersShouldChangeValues() {
        substance.setAmountMg(250);
        substance.setToxicityIndex(5);
        substance.setStatus(SubstanceStatus.PRESCRIPTION);
        assertEquals(250, substance.getAmountMg(), 0.0001);
        assertEquals(5, substance.getToxicityIndex());
        assertEquals(SubstanceStatus.PRESCRIPTION, substance.getStatus());
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNullName() {
        new ActiveSubstance(null, 1, 1, SubstanceStatus.ALLOWED);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectBlankName() {
        new ActiveSubstance("  ", 1, 1, SubstanceStatus.ALLOWED);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveAmount() {
        substance.setAmountMg(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNegativeToxicity() {
        substance.setToxicityIndex(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectTooHighToxicity() {
        substance.setToxicityIndex(11);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNullStatus() {
        substance.setStatus(null);
    }

    @Test
    public void equalsAndHashCodeShouldWork() {
        assertTrue(substance.equals(substance));
        assertEquals(substance, copy());
        assertEquals(substance.hashCode(), copy().hashCode());
        assertFalse(substance.equals(null));
        assertFalse(substance.equals("string"));

        ActiveSubstance other = copy();
        other.setAmountMg(1);
        assertNotEquals(substance, other);
        other = copy();
        other.setToxicityIndex(9);
        assertNotEquals(substance, other);
        other = copy();
        other.setStatus(SubstanceStatus.BANNED);
        assertNotEquals(substance, other);
        assertNotEquals(substance, new ActiveSubstance("Other", 500, 2, SubstanceStatus.ALLOWED));
    }

    @Test
    public void toStringShouldContainFields() {
        String text = substance.toString();
        assertTrue(text.contains("name='Aspirin'"));
        assertTrue(text.contains("status=ALLOWED"));
    }
}
