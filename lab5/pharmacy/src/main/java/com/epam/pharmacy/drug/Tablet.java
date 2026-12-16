package com.epam.pharmacy.drug;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.epam.pharmacy.api.Splittable;

public class Tablet extends Drug implements Splittable {

    private final int tabletsCount;
    private final boolean scored;   // есть ли риска для деления

    public Tablet(String name, LocalDate expirationDate, double dosePerKgMg, double maxDoseMg,
                  int tabletsCount, boolean scored) {
        super(name, expirationDate, dosePerKgMg, maxDoseMg);
        if (tabletsCount <= 0) {
            throw new IllegalArgumentException("Tablets count must be positive");
        }
        this.tabletsCount = tabletsCount;
        this.scored = scored;
    }

    public int getTabletsCount() {
        return tabletsCount;
    }

    @Override
    public boolean isSplittable() {
        return scored;
    }

    @Override
    public List<Double> split(int parts) {
        if (!scored) {
            throw new IllegalStateException("Tablet has no score line: " + getName());
        }
        if (parts < 2) {
            throw new IllegalArgumentException("Parts must be at least 2: " + parts);
        }
        List<Double> doses = new ArrayList<>();
        for (int i = 0; i < parts; i++) {
            doses.add(getTotalAmountMg() / parts);
        }
        return doses;
    }
}
