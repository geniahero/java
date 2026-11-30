package com.epam.railway.factory;

import com.epam.railway.entity.CoupeCarriage;
import com.epam.railway.entity.PassengerCarriage;

public class CoupeFactory extends CarriageFactory {
    @Override
    public PassengerCarriage createCarriage(long id, String manufacturer, int year, double weight,
                                            int speed, int capacity, int passengers, int luggage,
                                            boolean extraFeature) {
        return new CoupeCarriage(id, manufacturer, year, weight, speed, capacity, passengers, luggage, extraFeature);
    }
}