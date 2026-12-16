package com.epam.railway.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.epam.railway.entity.enums.ComfortLevel;

public class CarriagesTest {

    @Test
    public void coupeShouldHaveHighComfortAndConditioner() {
        CoupeCarriage coupe = new CoupeCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
        assertEquals(ComfortLevel.HIGH, coupe.getComfortLevel());
        assertTrue(coupe.isHasConditioner());
        coupe.setHasConditioner(false);
        assertFalse(coupe.isHasConditioner());
        assertTrue(coupe.toString().contains("hasConditioner=false"));
    }

    @Test
    public void luxuryShouldHaveLuxuryComfortAndShower() {
        LuxuryCarriage luxury = new LuxuryCarriage(2, "Siemens", 2020, 60.0, 200, 18, 10, 5, false);
        assertEquals(ComfortLevel.LUXURY, luxury.getComfortLevel());
        assertFalse(luxury.isHasShower());
        luxury.setHasShower(true);
        assertTrue(luxury.isHasShower());
        assertTrue(luxury.toString().contains("hasShower=true"));
    }

    @Test
    public void platzkartShouldHaveMediumComfortAndSideSeats() {
        PlatzkartCarriage platzkart = new PlatzkartCarriage(3, "TVZ", 2012, 48.5, 140, 54, 48, 60, true);
        assertEquals(ComfortLevel.MEDIUM, platzkart.getComfortLevel());
        assertTrue(platzkart.isSideSeatsAvailable());
        platzkart.setSideSeatsAvailable(false);
        assertFalse(platzkart.isSideSeatsAvailable());
        assertTrue(platzkart.toString().contains("isSideSeatsAvailable=false"));
    }
}
