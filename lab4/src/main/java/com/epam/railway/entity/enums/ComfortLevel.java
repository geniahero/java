package com.epam.railway.entity.enums;

public enum ComfortLevel {
    LUXURY(4),
    HIGH(3),
    MEDIUM(2),
    LOW(1);

    private final int weight;

    ComfortLevel(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}