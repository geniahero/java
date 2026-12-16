package com.epam.pharmacy.drug;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.epam.pharmacy.api.DosageCalculable;
import com.epam.pharmacy.api.Expirable;
import com.epam.pharmacy.api.Researchable;
import com.epam.pharmacy.api.SubstanceManagement;
import com.epam.pharmacy.entity.ActiveSubstance;
import com.epam.pharmacy.entity.ResearchReport;
import com.epam.pharmacy.entity.enums.SubstanceStatus;

public abstract class Drug implements SubstanceManagement, DosageCalculable, Researchable, Expirable {

    private final String name;
    private final LocalDate expirationDate;
    private final double dosePerKgMg;   // мг на кг массы тела
    private final double maxDoseMg;     // максимальная разовая доза
    private final List<ActiveSubstance> substances = new ArrayList<>();

    protected Drug(String name, LocalDate expirationDate, double dosePerKgMg, double maxDoseMg) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Drug name must not be empty");
        }
        if (expirationDate == null) {
            throw new IllegalArgumentException("Expiration date must not be null");
        }
        if (dosePerKgMg <= 0 || maxDoseMg <= 0) {
            throw new IllegalArgumentException("Doses must be positive");
        }
        this.name = name.trim();
        this.expirationDate = expirationDate;
        this.dosePerKgMg = dosePerKgMg;
        this.maxDoseMg = maxDoseMg;
    }

    public String getName() {
        return name;
    }

    @Override
    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public double getDosePerKgMg() {
        return dosePerKgMg;
    }

    public double getMaxDoseMg() {
        return maxDoseMg;
    }

    @Override
    public void addSubstance(ActiveSubstance substance) {
        if (substance == null) {
            throw new IllegalArgumentException("Substance must not be null");
        }
        if (findSubstance(substance.getName()).isPresent()) {
            throw new IllegalArgumentException("Substance already added: " + substance.getName());
        }
        substances.add(substance);
    }

    @Override
    public Optional<ActiveSubstance> findSubstance(String substanceName) {
        return substances.stream()
                .filter(s -> s.getName().equalsIgnoreCase(substanceName))
                .findFirst();
    }

    @Override
    public List<ActiveSubstance> getSubstances() {
        return Collections.unmodifiableList(substances);
    }

    @Override
    public void changeStatus(String substanceName, SubstanceStatus status) {
        requireSubstance(substanceName).setStatus(status);
    }

    @Override
    public void updateSubstance(String substanceName, double amountMg, int toxicityIndex) {
        ActiveSubstance substance = requireSubstance(substanceName);
        substance.setAmountMg(amountMg);
        substance.setToxicityIndex(toxicityIndex);
    }

    @Override
    public String getSubstanceInfo(String substanceName) {
        return requireSubstance(substanceName).toString();
    }

    @Override
    public double calculateDose(double weightKg) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be positive: " + weightKg);
        }
        if (isBanned()) {
            throw new IllegalStateException("Drug contains a banned substance: " + name);
        }
        return Math.min(weightKg * dosePerKgMg, maxDoseMg);
    }

    @Override
    public ResearchReport research(String substanceName) {
        return new ResearchReport(requireSubstance(substanceName));
    }

    /** Есть ли в препарате запрещенное вещество. */
    public boolean isBanned() {
        return hasSubstanceWithStatus(SubstanceStatus.BANNED);
    }

    /** Нужен ли рецепт (и нет ли запрещенных веществ). */
    public boolean isPrescriptionRequired() {
        return !isBanned() && hasSubstanceWithStatus(SubstanceStatus.PRESCRIPTION);
    }

    /** Суммарное количество действующих веществ в одной единице препарата, мг. */
    public double getTotalAmountMg() {
        return substances.stream().mapToDouble(ActiveSubstance::getAmountMg).sum();
    }

    private boolean hasSubstanceWithStatus(SubstanceStatus status) {
        return substances.stream().anyMatch(s -> s.getStatus() == status);
    }

    private ActiveSubstance requireSubstance(String substanceName) {
        return findSubstance(substanceName).orElseThrow(
                () -> new java.util.NoSuchElementException("Substance not found: " + substanceName));
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', expirationDate=" + expirationDate
                + ", substances=" + substances + '}';
    }
}
