package com.epam.railway.factory;

import com.epam.railway.entity.PassengerCarriage;

public abstract class CarriageFactory {
    
    public abstract PassengerCarriage createCarriage(long id, String manufacturer, 
                                                     int year, double weight, 
                                                     int speed, int capacity, 
                                                     int passengers, int luggage, 
                                                     boolean extraFeature);
}