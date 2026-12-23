package com.epam.finance.model;

public interface Validatable {

    /**
     * @throws com.epam.finance.exception.ValidationException если данные некорректны
     */
    void validate();
}
