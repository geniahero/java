package com.epam.railway.entity.enums;

import java.util.Optional;

public enum CarriageType {
    COUPE,
    PLATZKART,
    LUXURY;

    public static Optional<CarriageType> fromString(String value) {
        if (value == null) {
            return Optional.empty();
        }
        String normalized = value.trim();
        for (CarriageType type : values()) {
            if (type.name().equalsIgnoreCase(normalized)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}
