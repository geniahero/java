package com.epam.pharmacy.drug;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

import com.epam.pharmacy.entity.ActiveSubstance;
import com.epam.pharmacy.entity.ResearchReport;
import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class DrugTest {

    private static final LocalDate EXPIRATION = LocalDate.of(2030, 1, 1);

    private Drug drug;

    @Before
    public void setUp() {
        drug = new Tablet("Aspirin", EXPIRATION, 10, 1000, 20, true);
        drug.addSubstance(new ActiveSubstance("Acid", 500, 2, SubstanceStatus.ALLOWED));
    }

    @Test
    public void gettersShouldReturnValues() {
        assertEquals("Aspirin", drug.getName());
        assertEquals(EXPIRATION, drug.getExpirationDate());
        assertEquals(10, drug.getDosePerKgMg(), 0.0001);
        assertEquals(1000, drug.getMaxDoseMg(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectBlankName() {
        new Tablet(" ", EXPIRATION, 10, 1000, 20, true);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNullName() {
        new Tablet(null, EXPIRATION, 10, 1000, 20, true);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNullExpiration() {
        new Tablet("A", null, 10, 1000, 20, true);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveDosePerKg() {
        new Tablet("A", EXPIRATION, 0, 1000, 20, true);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveMaxDose() {
        new Tablet("A", EXPIRATION, 10, 0, 20, true);
    }

    @Test
    public void addedSubstanceShouldBeFoundIgnoringCase() {
        assertTrue(drug.findSubstance("acid").isPresent());
        assertFalse(drug.findSubstance("unknown").isPresent());
        assertEquals(1, drug.getSubstances().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectDuplicateSubstance() {
        drug.addSubstance(new ActiveSubstance("ACID", 100, 1, SubstanceStatus.ALLOWED));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNullSubstance() {
        drug.addSubstance(null);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void substancesListShouldBeUnmodifiable() {
        drug.getSubstances().clear();
    }

    @Test
    public void shouldChangeStatus() {
        drug.changeStatus("Acid", SubstanceStatus.PRESCRIPTION);
        assertEquals(SubstanceStatus.PRESCRIPTION, drug.findSubstance("Acid").get().getStatus());
    }

    @Test(expected = NoSuchElementException.class)
    public void changeStatusOfUnknownSubstanceShouldFail() {
        drug.changeStatus("unknown", SubstanceStatus.BANNED);
    }

    @Test
    public void shouldUpdateSubstance() {
        drug.updateSubstance("Acid", 300, 4);
        ActiveSubstance substance = drug.findSubstance("Acid").get();
        assertEquals(300, substance.getAmountMg(), 0.0001);
        assertEquals(4, substance.getToxicityIndex());
    }

    @Test
    public void shouldReturnSubstanceInfo() {
        assertTrue(drug.getSubstanceInfo("Acid").contains("name='Acid'"));
    }

    @Test
    public void doseShouldBeWeightTimesDosePerKg() {
        assertEquals(700, drug.calculateDose(70), 0.0001);
    }

    @Test
    public void doseShouldBeLimitedByMaxDose() {
        assertEquals(1000, drug.calculateDose(150), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void doseForNonPositiveWeightShouldFail() {
        drug.calculateDose(0);
    }

    @Test(expected = IllegalStateException.class)
    public void doseForBannedDrugShouldFail() {
        drug.changeStatus("Acid", SubstanceStatus.BANNED);
        drug.calculateDose(70);
    }

    @Test
    public void researchShouldReturnReport() {
        ResearchReport report = drug.research("Acid");
        assertEquals("Acid", report.getSubstanceName());
        assertTrue(report.isSafe());
    }

    @Test(expected = NoSuchElementException.class)
    public void researchOfUnknownSubstanceShouldFail() {
        drug.research("unknown");
    }

    @Test
    public void shouldDetectBannedAndPrescription() {
        assertFalse(drug.isBanned());
        assertFalse(drug.isPrescriptionRequired());

        drug.changeStatus("Acid", SubstanceStatus.PRESCRIPTION);
        assertFalse(drug.isBanned());
        assertTrue(drug.isPrescriptionRequired());

        drug.changeStatus("Acid", SubstanceStatus.BANNED);
        assertTrue(drug.isBanned());
        assertFalse(drug.isPrescriptionRequired());
    }

    @Test
    public void shouldSumSubstancesAmount() {
        drug.addSubstance(new ActiveSubstance("Caffeine", 50, 3, SubstanceStatus.ALLOWED));
        assertEquals(550, drug.getTotalAmountMg(), 0.0001);
    }

    @Test
    public void expirationShouldBeChecked() {
        assertFalse(drug.isExpired(EXPIRATION));
        assertFalse(drug.isExpired(EXPIRATION.minusDays(1)));
        assertTrue(drug.isExpired(EXPIRATION.plusDays(1)));
    }

    @Test
    public void toStringShouldContainClassAndName() {
        String text = drug.toString();
        assertTrue(text.startsWith("Tablet{"));
        assertTrue(text.contains("name='Aspirin'"));
        assertSame(drug.getSubstances().get(0), drug.findSubstance("Acid").get());
    }
}
