package com.epam.railway.comparator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import com.epam.railway.entity.CoupeCarriage;
import com.epam.railway.entity.LuxuryCarriage;
import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.PlatzkartCarriage;

public class ComfortLevelComparatorTest {

    private final ComfortLevelComparator comparator = new ComfortLevelComparator();

    private final PassengerCarriage platzkart = new PlatzkartCarriage(3, "TVZ", 2012, 48.5, 140, 54, 48, 60, false);
    private final PassengerCarriage coupe = new CoupeCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
    private final PassengerCarriage luxury = new LuxuryCarriage(2, "Siemens", 2020, 60.0, 200, 18, 10, 5, true);

    @Test
    public void lowerComfortShouldBeLess() {
        assertTrue(comparator.compare(platzkart, coupe) < 0);
        assertTrue(comparator.compare(luxury, coupe) > 0);
    }

    @Test
    public void sameComfortShouldBeComparedById() {
        PassengerCarriage otherCoupe = new CoupeCarriage(7, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
        assertTrue(comparator.compare(coupe, otherCoupe) < 0);
        assertTrue(comparator.compare(otherCoupe, coupe) > 0);
        assertEquals(0, comparator.compare(coupe, coupe));
    }

    @Test
    public void shouldSortListFromLowToHighComfort() {
        List<PassengerCarriage> list = Arrays.asList(luxury, coupe, platzkart);
        list.sort(comparator);
        assertEquals(Arrays.asList(platzkart, coupe, luxury), list);
    }
}
