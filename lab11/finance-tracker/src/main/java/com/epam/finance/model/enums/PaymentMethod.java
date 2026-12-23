package com.epam.finance.model.enums;

public enum PaymentMethod {
    CASH("Наличные"),
    CARD("Карта"),
    TRANSFER("Перевод");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
