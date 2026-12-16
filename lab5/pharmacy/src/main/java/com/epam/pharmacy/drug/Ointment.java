package com.epam.pharmacy.drug;

import java.time.LocalDate;

import com.epam.pharmacy.api.Applicable;

public class Ointment extends Drug implements Applicable {

    private double massGrams;
    private final double gramsPerSquareCm;

    public Ointment(String name, LocalDate expirationDate, double dosePerKgMg, double maxDoseMg,
                    double massGrams, double gramsPerSquareCm) {
        super(name, expirationDate, dosePerKgMg, maxDoseMg);
        if (massGrams <= 0 || gramsPerSquareCm <= 0) {
            throw new IllegalArgumentException("Mass and consumption must be positive");
        }
        this.massGrams = massGrams;
        this.gramsPerSquareCm = gramsPerSquareCm;
    }

    public double getMassGrams() {
        return massGrams;
    }

    public double getGramsPerSquareCm() {
        return gramsPerSquareCm;
    }

    @Override
    public double calculateAmount(double areaCm2) {
        if (areaCm2 <= 0) {
            throw new IllegalArgumentException("Area must be positive: " + areaCm2);
        }
        return areaCm2 * gramsPerSquareCm;
    }

    @Override
    public double apply(double areaCm2) {
        double amount = calculateAmount(areaCm2);
        if (amount > massGrams) {
            throw new IllegalStateException("Not enough ointment: need " + amount + " g, left " + massGrams + " g");
        }
        massGrams -= amount;
        return amount;
    }
}
