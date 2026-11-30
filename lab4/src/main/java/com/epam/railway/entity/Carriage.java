package com.epam.railway.entity;

public abstract class Carriage extends RollingStock {

    private int capacity; // максимальное число пассажиров/мест

    protected Carriage(long id, String manufacturer, int yearOfManufacture,
                       double tareWeight, int maxSpeed, int capacity) {
        super(id, manufacturer, yearOfManufacture, tareWeight, maxSpeed);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return super.toString() + ", capacity=" + capacity;
    }
}