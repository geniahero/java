package com.epam.railway.creator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

import com.epam.railway.entity.CoupeCarriage;
import com.epam.railway.entity.LuxuryCarriage;
import com.epam.railway.entity.PlatzkartCarriage;
import com.epam.railway.entity.Train;

public class TrainCreatorTest {

    private final TrainCreator creator = new TrainCreator();

    @Test
    public void shouldCreateCarriagesOfAllTypes() {
        List<String> lines = Arrays.asList(
                "COUPE;1;ТВЗ;2015;50.0;160;36;20;15;true",
                "LUXURY;2;Siemens;2020;60.0;200;18;10;5;true",
                "PLATZKART;3;ТВЗ;2012;48.5;140;54;48;60;false");

        Train train = creator.createTrain("Express", lines);

        assertEquals("Express", train.getName());
        assertEquals(3, train.getCarriages().size());
        assertTrue(train.getCarriages().get(0) instanceof CoupeCarriage);
        assertTrue(train.getCarriages().get(1) instanceof LuxuryCarriage);
        assertTrue(train.getCarriages().get(2) instanceof PlatzkartCarriage);
    }

    @Test
    public void shouldIgnoreInvalidLines() {
        List<String> lines = Arrays.asList(
                "COUPE;1;ТВЗ;2015;50.0;160;36;20;15;true",
                "BUS;8;Unknown;2015;50.0;160;36;20;15;true",
                "",
                "garbage",
                "COUPE;12;ТВЗ;2015;50.0;160;36;40;15;true");

        Train train = creator.createTrain("Express", lines);

        assertEquals(1, train.getCarriages().size());
        assertEquals(1, train.getCarriages().get(0).getId());
    }

    @Test
    public void shouldCreateEmptyTrainFromEmptyData() {
        Train train = creator.createTrain("Empty", Collections.<String>emptyList());
        assertTrue(train.getCarriages().isEmpty());
    }
}
