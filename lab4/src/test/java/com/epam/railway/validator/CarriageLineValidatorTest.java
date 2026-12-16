package com.epam.railway.validator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.Year;

import org.junit.Test;

public class CarriageLineValidatorTest {

    private final CarriageLineValidator validator = new CarriageLineValidator();

    @Test
    public void shouldAcceptCorrectLines() {
        assertTrue(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;20;15;true"));
        assertTrue(validator.isValid(" luxury ; 2 ; Siemens ; 2020 ; 60 ; 200 ; 18 ; 18 ; 0 ; FALSE "));
        assertTrue(validator.isValid("PLATZKART;3;ТВЗ;2012;48.5;140;54;0;0;false"));
    }

    @Test
    public void shouldRejectNullAndBlank() {
        assertFalse(validator.isValid(null));
        assertFalse(validator.isValid(""));
        assertFalse(validator.isValid("   "));
    }

    @Test
    public void shouldRejectWrongFieldsCount() {
        assertFalse(validator.isValid("LUXURY;2;Siemens;2020;60.0;200;18;10;5"));
        assertFalse(validator.isValid("LUXURY;2;Siemens;2020;60.0;200;18;10;5;true;extra"));
    }

    @Test
    public void shouldRejectWrongType() {
        assertFalse(validator.isValid("BUS;1;ТВЗ;2015;50.0;160;36;20;15;true"));
    }

    @Test
    public void shouldRejectWrongId() {
        assertFalse(validator.isValid("COUPE;abc;ТВЗ;2015;50.0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;0;ТВЗ;2015;50.0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;-5;ТВЗ;2015;50.0;160;36;20;15;true"));
    }

    @Test
    public void shouldRejectEmptyManufacturer() {
        assertFalse(validator.isValid("COUPE;1;  ;2015;50.0;160;36;20;15;true"));
    }

    @Test
    public void shouldRejectWrongYear() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;1850;50.0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;" + (Year.now().getValue() + 1) + ";50.0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;year;50.0;160;36;20;15;true"));
    }

    @Test
    public void shouldRejectWrongTareWeight() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;-50.0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;500.0;160;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;heavy;160;36;20;15;true"));
    }

    @Test
    public void shouldRejectWrongSpeed() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;0;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;999;36;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;fast;36;20;15;true"));
    }

    @Test
    public void shouldRejectWrongCapacity() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;0;0;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;1000;20;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;many;20;15;true"));
    }

    @Test
    public void shouldRejectWrongPassengers() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;40;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;-1;15;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;some;15;true"));
    }

    @Test
    public void shouldRejectWrongLuggage() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;20;-1;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;20;5000;true"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;20;bags;true"));
    }

    @Test
    public void shouldRejectWrongFlag() {
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;20;15;maybe"));
        assertFalse(validator.isValid("COUPE;1;ТВЗ;2015;50.0;160;36;20;15;"));
    }
}
