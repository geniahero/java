package com.epam.railway.entity;

import java.util.Objects;

import com.epam.railway.entity.enums.ComfortLevel;

public abstract class PassengerCarriage extends Carriage {

    private int passengers;          // фактическое число пассажиров
    private int luggage;             // единиц багажа
    private ComfortLevel comfortLevel;

    protected PassengerCarriage(long id, String manufacturer, int yearOfManufacture,
                                double tareWeight, int maxSpeed, int capacity,
                                int passengers, int luggage, ComfortLevel comfortLevel) {
        super(id, manufacturer, yearOfManufacture, tareWeight, maxSpeed, capacity);
        this.passengers = passengers;
        this.luggage = luggage;
        this.comfortLevel = comfortLevel;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    public int getLuggage() {
        return luggage;
    }

    public void setLuggage(int luggage) {
        this.luggage = luggage;
    }

    public ComfortLevel getComfortLevel() {
        return comfortLevel;
    }

    public void setComfortLevel(ComfortLevel comfortLevel) {
        this.comfortLevel = comfortLevel;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PassengerCarriage that = (PassengerCarriage) o;
        return passengers == that.passengers
                && luggage == that.luggage
                && comfortLevel == that.comfortLevel;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), passengers, luggage, comfortLevel);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", passengers=" + passengers +
                ", luggage=" + luggage +
                ", comfortLevel=" + comfortLevel;
    }
}