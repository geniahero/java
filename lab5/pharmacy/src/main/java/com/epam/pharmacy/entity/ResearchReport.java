package com.epam.pharmacy.entity;

import com.epam.pharmacy.entity.enums.SubstanceStatus;

/**
 * Результат исследования действующего вещества.
 */
public class ResearchReport {

    private static final int HIGH_TOXICITY = 7;

    private final String substanceName;
    private final SubstanceStatus status;
    private final int toxicityIndex;
    private final boolean safe;
    private final String recommendation;

    public ResearchReport(ActiveSubstance substance) {
        this.substanceName = substance.getName();
        this.status = substance.getStatus();
        this.toxicityIndex = substance.getToxicityIndex();
        this.safe = status != SubstanceStatus.BANNED && toxicityIndex < HIGH_TOXICITY;
        this.recommendation = buildRecommendation();
    }

    private String buildRecommendation() {
        if (status == SubstanceStatus.BANNED) {
            return "Use is prohibited";
        }
        if (toxicityIndex >= HIGH_TOXICITY) {
            return "High toxicity: use only under medical supervision";
        }
        if (status == SubstanceStatus.PRESCRIPTION) {
            return "Use only by prescription";
        }
        return "Safe for general use";
    }

    public String getSubstanceName() {
        return substanceName;
    }

    public SubstanceStatus getStatus() {
        return status;
    }

    public int getToxicityIndex() {
        return toxicityIndex;
    }

    public boolean isSafe() {
        return safe;
    }

    public String getRecommendation() {
        return recommendation;
    }

    @Override
    public String toString() {
        return "ResearchReport{substance='" + substanceName + "', status=" + status
                + ", toxicity=" + toxicityIndex + ", safe=" + safe
                + ", recommendation='" + recommendation + "'}";
    }
}
