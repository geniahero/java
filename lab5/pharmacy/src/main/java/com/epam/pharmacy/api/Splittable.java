package com.epam.pharmacy.api;

import java.util.List;

//Возможности таблетки: деление на части.
public interface Splittable {

    boolean isSplittable();

    List<Double> split(int parts);
}
