package com.epam.pharmacy.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class ResearchReportTest {

    private ResearchReport report(int toxicity, SubstanceStatus status) {
        return new ResearchReport(new ActiveSubstance("X", 10, toxicity, status));
    }

    @Test
    public void allowedLowToxicityShouldBeSafe() {
        ResearchReport report = report(2, SubstanceStatus.ALLOWED);
        assertTrue(report.isSafe());
        assertEquals("Safe for general use", report.getRecommendation());
        assertEquals("X", report.getSubstanceName());
        assertEquals(SubstanceStatus.ALLOWED, report.getStatus());
        assertEquals(2, report.getToxicityIndex());
    }

    @Test
    public void prescriptionShouldRequirePrescription() {
        ResearchReport report = report(3, SubstanceStatus.PRESCRIPTION);
        assertTrue(report.isSafe());
        assertEquals("Use only by prescription", report.getRecommendation());
    }

    @Test
    public void highToxicityShouldBeUnsafe() {
        ResearchReport report = report(7, SubstanceStatus.ALLOWED);
        assertFalse(report.isSafe());
        assertTrue(report.getRecommendation().startsWith("High toxicity"));
    }

    @Test
    public void bannedShouldBeProhibited() {
        ResearchReport report = report(1, SubstanceStatus.BANNED);
        assertFalse(report.isSafe());
        assertEquals("Use is prohibited", report.getRecommendation());
        assertTrue(report.toString().contains("Use is prohibited"));
    }
}
