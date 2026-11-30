package com.epam.railway.entity;

import com.epam.railway.entity.enums.ComfortLevel;

public class PlatzkartCarriage extends PassengerCarriage {

    private boolean isSideSeatsAvailable;

    public PlatzkartCarriage(long id, String manufacturer, int yearOfManufacture,
                             double tareWeight, int maxSpeed, int capacity,
                             int passengers, int luggage, boolean isSideSeatsAvailable) {
        // Уровень комфорта MEDIUM
        super(id, manufacturer, yearOfManufacture, tareWeight, maxSpeed, capacity,
                passengers, luggage, ComfortLevel.MEDIUM);
        this.isSideSeatsAvailable = isSideSeatsAvailable;
    }

    public boolean isSideSeatsAvailable() {
        return isSideSeatsAvailable;
    }

    public void setSideSeatsAvailable(boolean sideSeatsAvailable) {
        isSideSeatsAvailable = sideSeatsAvailable;
    }

    @Override
    public String toString() {
        return super.toString() + ", isSideSeatsAvailable=" + isSideSeatsAvailable;
    }
}