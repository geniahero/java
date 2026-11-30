package com.epam.railway.entity;

import com.epam.railway.entity.enums.ComfortLevel;

public class CoupeCarriage extends PassengerCarriage {

    private boolean hasConditioner; // Уникальное свойство для купе

    public CoupeCarriage(long id, String manufacturer, int yearOfManufacture,
                         double tareWeight, int maxSpeed, int capacity,
                         int passengers, int luggage, boolean hasConditioner) {
        super(id, manufacturer, yearOfManufacture, tareWeight, maxSpeed, capacity,
                passengers, luggage, ComfortLevel.HIGH);
        this.hasConditioner = hasConditioner;
    }

    public boolean isHasConditioner() {
        return hasConditioner;
    }

    public void setHasConditioner(boolean hasConditioner) {
        this.hasConditioner = hasConditioner;
    }

    @Override
    public String toString() {
        return super.toString() + ", hasConditioner=" + hasConditioner;
    }
}