package com.epam.railway.entity;

import com.epam.railway.entity.enums.ComfortLevel;

public class LuxuryCarriage extends PassengerCarriage {

    private boolean hasShower; // Уникальное свойство для люкса

    public LuxuryCarriage(long id, String manufacturer, int yearOfManufacture,
                          double tareWeight, int maxSpeed, int capacity,
                          int passengers, int luggage, boolean hasShower) {
        // Уровень комфорта LUXURY
        super(id, manufacturer, yearOfManufacture, tareWeight, maxSpeed, capacity,
                passengers, luggage, ComfortLevel.LUXURY);
        this.hasShower = hasShower;
    }

    public boolean isHasShower() {
        return hasShower;
    }

    public void setHasShower(boolean hasShower) {
        this.hasShower = hasShower;
    }

    @Override
    public String toString() {
        return super.toString() + ", hasShower=" + hasShower;
    }
}