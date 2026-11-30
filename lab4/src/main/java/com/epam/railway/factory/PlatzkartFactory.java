package com.epam.railway.factory;

import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.PlatzkartCarriage;

public class PlatzkartFactory extends CarriageFactory {
    @Override
    public PassengerCarriage createCarriage(long id, String manufacturer, int year, double weight,
                                            int speed, int capacity, int passengers, int luggage,
                                            boolean extraFeature) {
        return new PlatzkartCarriage(id, manufacturer, year, weight, speed, capacity, passengers, luggage, extraFeature);
    }
}