package com.epam.pharmacy.api;

//Возможности раствора: разведение.
public interface Dilutable {

    double getConcentration();

    double dilute(double waterMl);
}
