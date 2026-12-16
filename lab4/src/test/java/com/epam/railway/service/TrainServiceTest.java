package com.epam.railway.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import com.epam.railway.entity.CoupeCarriage;
import com.epam.railway.entity.LuxuryCarriage;
import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.PlatzkartCarriage;
import com.epam.railway.entity.Train;

public class TrainServiceTest {

    private final TrainService service = new TrainService();

    private Train train;
    private PassengerCarriage coupe;
    private PassengerCarriage luxury;
    private PassengerCarriage platzkart;

    @Before
    public void setUp() {
        coupe = new CoupeCarriage(1, "TVZ", 2015, 50.0, 160, 36, 20, 15, true);
        luxury = new LuxuryCarriage(2, "Siemens", 2020, 60.0, 200, 18, 10, 5, true);
        platzkart = new PlatzkartCarriage(3, "TVZ", 2012, 48.5, 140, 54, 48, 60, false);
        train = new Train("Express");
        train.addCarriage(coupe);
        train.addCarriage(luxury);
        train.addCarriage(platzkart);
    }

    @Test
    public void shouldCountPassengers() {
        assertEquals(78, service.countPassengers(train));
    }

    @Test
    public void shouldCountLuggage() {
        assertEquals(80, service.countLuggage(train));
    }

    @Test
    public void shouldCountZeroForEmptyTrain() {
        Train empty = new Train("Empty");
        assertEquals(0, service.countPassengers(empty));
        assertEquals(0, service.countLuggage(empty));
    }

    @Test
    public void shouldSortByComfortWithoutChangingTrain() {
        List<PassengerCarriage> sorted = service.sortByComfort(train);

        assertEquals(Arrays.asList(platzkart, coupe, luxury), sorted);
        assertEquals(Arrays.asList(coupe, luxury, platzkart), train.getCarriages());
    }

    @Test
    public void shouldFindCarriagesInPassengersRange() {
        List<PassengerCarriage> found = service.findByPassengersRange(train, 10, 20);
        assertEquals(Arrays.asList(coupe, luxury), found);
    }

    @Test
    public void rangeBoundsShouldBeInclusive() {
        assertEquals(Arrays.asList(platzkart), service.findByPassengersRange(train, 48, 48));
    }

    @Test
    public void shouldFindNothingOutsideRangeOrWithWrongBounds() {
        assertTrue(service.findByPassengersRange(train, 100, 200).isEmpty());
        assertTrue(service.findByPassengersRange(train, 30, 10).isEmpty());
    }
}
