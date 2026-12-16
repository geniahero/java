package com.epam.pharmacy.api;

import java.time.LocalDate;

public interface Expirable {

    LocalDate getExpirationDate();

    default boolean isExpired(LocalDate date) {
        return date.isAfter(getExpirationDate());
    }
}
