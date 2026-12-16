package com.epam.pharmacy.api;

//Возможности мази: нанесение на поверхность кожи.
public interface Applicable {

    double calculateAmount(double areaCm2);

    double apply(double areaCm2);
}
