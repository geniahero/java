package com.epam.pharmacy.drug;

import java.time.LocalDate;

import com.epam.pharmacy.api.Dilutable;

public class Solution extends Drug implements Dilutable {

    private double volumeMl;

    public Solution(String name, LocalDate expirationDate, double dosePerKgMg, double maxDoseMg,
                    double volumeMl) {
        super(name, expirationDate, dosePerKgMg, maxDoseMg);
        if (volumeMl <= 0) {
            throw new IllegalArgumentException("Volume must be positive");
        }
        this.volumeMl = volumeMl;
    }

    public double getVolumeMl() {
        return volumeMl;
    }

    @Override
    public double getConcentration() {
        return getTotalAmountMg() / volumeMl;
    }

    @Override
    public double dilute(double waterMl) {
        if (waterMl <= 0) {
            throw new IllegalArgumentException("Water volume must be positive: " + waterMl);
        }
        volumeMl += waterMl;
        return getConcentration();
    }
}
