package com.epam.railway.factory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.epam.railway.entity.CoupeCarriage;
import com.epam.railway.entity.LuxuryCarriage;
import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.PlatzkartCarriage;
import com.epam.railway.entity.enums.CarriageType;

public class FactoriesTest {

    @Test
    public void coupeFactoryShouldCreateCoupe() {
        PassengerCarriage carriage = new CoupeFactory()
                .createCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
        assertTrue(carriage instanceof CoupeCarriage);
        assertEquals(1, carriage.getId());
        assertEquals(20, carriage.getPassengers());
    }

    @Test
    public void luxuryFactoryShouldCreateLuxury() {
        PassengerCarriage carriage = new LuxuryFactory()
                .createCarriage(2, "Siemens", 2020, 60.0, 200, 18, 10, 5, true);
        assertTrue(carriage instanceof LuxuryCarriage);
        assertEquals(10, carriage.getPassengers());
    }

    @Test
    public void platzkartFactoryShouldCreatePlatzkart() {
        PassengerCarriage carriage = new PlatzkartFactory()
                .createCarriage(3, "TVZ", 2012, 48.5, 140, 54, 48, 60, false);
        assertTrue(carriage instanceof PlatzkartCarriage);
        assertEquals(48, carriage.getPassengers());
    }

    @Test
    public void providerShouldReturnFactoryForEachType() {
        assertTrue(CarriageFactory.getFactory(CarriageType.COUPE) instanceof CoupeFactory);
        assertTrue(CarriageFactory.getFactory(CarriageType.PLATZKART) instanceof PlatzkartFactory);
        assertTrue(CarriageFactory.getFactory(CarriageType.LUXURY) instanceof LuxuryFactory);
        assertSame(CarriageFactory.getFactory(CarriageType.COUPE), CarriageFactory.getFactory(CarriageType.COUPE));
    }
}
