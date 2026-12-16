package com.epam.city.entity.enums;

public enum PlaceType {
    AVENUE("Avenue", "m"),
    STREET("Street", "m"),
    SQUARE("Square", "m2");

    private final String title;
    private final String unit;

    PlaceType(String title, String unit) {
        this.title = title;
        this.unit = unit;
    }

    public String getTitle() {
        return title;
    }

    // Единица измерения размера
    public String getUnit() {
        return unit;
    }
}
