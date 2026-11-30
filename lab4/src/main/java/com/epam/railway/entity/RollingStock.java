package com.epam.railway.entity;

import java.util.Objects;

public abstract class RollingStock {

    private long id;
    private String manufacturer;
    private int yearOfManufacture;
    private double tareWeight;      // масса тары, тонн
    private int maxSpeed;           // км/ч

    protected RollingStock(long id, String manufacturer, int yearOfManufacture,
                           double tareWeight, int maxSpeed) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.yearOfManufacture = yearOfManufacture;
        this.tareWeight = tareWeight;
        this.maxSpeed = maxSpeed;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }

    public double getTareWeight() {
        return tareWeight;
    }

    public void setTareWeight(double tareWeight) {
        this.tareWeight = tareWeight;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RollingStock that = (RollingStock) o;
        return id == that.id
                && yearOfManufacture == that.yearOfManufacture
                && Double.compare(that.tareWeight, tareWeight) == 0
                && maxSpeed == that.maxSpeed
                && Objects.equals(manufacturer, that.manufacturer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, manufacturer, yearOfManufacture, tareWeight, maxSpeed);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "id=" + id +
                ", manufacturer='" + manufacturer + '\'' +
                ", yearOfManufacture=" + yearOfManufacture +
                ", tareWeight=" + tareWeight +
                ", maxSpeed=" + maxSpeed +
                '}';
    }
}