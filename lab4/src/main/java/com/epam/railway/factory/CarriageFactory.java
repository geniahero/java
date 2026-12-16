package com.epam.railway.factory;

import java.util.EnumMap;
import java.util.Map;

import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.enums.CarriageType;

public abstract class CarriageFactory {
    public static CarriageFactory getFactory(CarriageType type) {
        if (type == null) {
            throw new IllegalArgumentException("Carriage type must not be null");
        }
        return Registry.FACTORIES.get(type);
    }

    public abstract PassengerCarriage createCarriage(long id, String manufacturer,
                                                     int year, double weight,
                                                     int speed, int capacity,
                                                     int passengers, int luggage,
                                                     boolean extraFeature);

    private static final class Registry {

        private static final Map<CarriageType, CarriageFactory> FACTORIES = new EnumMap<>(CarriageType.class);

        static {
            FACTORIES.put(CarriageType.COUPE, new CoupeFactory());
            FACTORIES.put(CarriageType.PLATZKART, new PlatzkartFactory());
            FACTORIES.put(CarriageType.LUXURY, new LuxuryFactory());
        }

        private Registry() {
        }
    }
}