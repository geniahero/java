package com.epam.pharmacy.entity;

import java.util.Objects;

import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class ActiveSubstance {

    private static final int MIN_TOXICITY = 0;
    private static final int MAX_TOXICITY = 10;

    private final String name;
    private double amountMg;          // количество вещества в одной единице препарата, мг
    private int toxicityIndex;        // 0..10
    private SubstanceStatus status;

    public ActiveSubstance(String name, double amountMg, int toxicityIndex, SubstanceStatus status) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Substance name must not be empty");
        }
        this.name = name.trim();
        setAmountMg(amountMg);
        setToxicityIndex(toxicityIndex);
        setStatus(status);
    }

    public String getName() {
        return name;
    }

    public double getAmountMg() {
        return amountMg;
    }

    public void setAmountMg(double amountMg) {
        if (amountMg <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amountMg);
        }
        this.amountMg = amountMg;
    }

    public int getToxicityIndex() {
        return toxicityIndex;
    }

    public void setToxicityIndex(int toxicityIndex) {
        if (toxicityIndex < MIN_TOXICITY || toxicityIndex > MAX_TOXICITY) {
            throw new IllegalArgumentException("Toxicity must be in [0; 10]: " + toxicityIndex);
        }
        this.toxicityIndex = toxicityIndex;
    }

    public SubstanceStatus getStatus() {
        return status;
    }

    public void setStatus(SubstanceStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ActiveSubstance that = (ActiveSubstance) o;
        return Double.compare(that.amountMg, amountMg) == 0
                && toxicityIndex == that.toxicityIndex
                && name.equals(that.name)
                && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, amountMg, toxicityIndex, status);
    }

    @Override
    public String toString() {
        return "ActiveSubstance{name='" + name + "', amountMg=" + amountMg
                + ", toxicityIndex=" + toxicityIndex + ", status=" + status + '}';
    }
}
