package com.epam.railway.parser;

import com.epam.railway.entity.enums.CarriageType;

public class CarriageParameters {

    private final CarriageType type;
    private final long id;
    private final String manufacturer;
    private final int year;
    private final double tareWeight;
    private final int maxSpeed;
    private final int capacity;
    private final int passengers;
    private final int luggage;
    private final boolean extraFeature;

    public CarriageParameters(CarriageType type, long id, String manufacturer, int year,
                              double tareWeight, int maxSpeed, int capacity,
                              int passengers, int luggage, boolean extraFeature) {
        this.type = type;
        this.id = id;
        this.manufacturer = manufacturer;
        this.year = year;
        this.tareWeight = tareWeight;
        this.maxSpeed = maxSpeed;
        this.capacity = capacity;
        this.passengers = passengers;
        this.luggage = luggage;
        this.extraFeature = extraFeature;
    }

    public CarriageType getType() {
        return type;
    }

    public long getId() {
        return id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYear() {
        return year;
    }

    public double getTareWeight() {
        return tareWeight;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getPassengers() {
        return passengers;
    }

    public int getLuggage() {
        return luggage;
    }

    public boolean isExtraFeature() {
        return extraFeature;
    }
}
