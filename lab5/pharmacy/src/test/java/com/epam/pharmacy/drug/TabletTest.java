package com.epam.pharmacy.drug;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;

import org.junit.Test;

import com.epam.pharmacy.entity.ActiveSubstance;
import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class TabletTest {

    private Tablet tablet(boolean scored) {
        Tablet tablet = new Tablet("Aspirin", LocalDate.of(2030, 1, 1), 10, 1000, 20, scored);
        tablet.addSubstance(new ActiveSubstance("Acid", 500, 2, SubstanceStatus.ALLOWED));
        return tablet;
    }

    @Test
    public void scoredTabletShouldBeSplittable() {
        Tablet tablet = tablet(true);
        assertTrue(tablet.isSplittable());
        assertEquals(20, tablet.getTabletsCount());
        assertEquals(Arrays.asList(250.0, 250.0), tablet.split(2));
        assertEquals(4, tablet.split(4).size());
    }

    @Test(expected = IllegalStateException.class)
    public void tabletWithoutScoreShouldNotSplit() {
        Tablet tablet = tablet(false);
        assertFalse(tablet.isSplittable());
        tablet.split(2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void splitIntoLessThanTwoPartsShouldFail() {
        tablet(true).split(1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNonPositiveCount() {
        new Tablet("A", LocalDate.of(2030, 1, 1), 10, 1000, 0, true);
    }
}
