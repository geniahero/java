package com.epam.city.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.epam.city.entity.enums.PlaceType;

public class CityTest {

    private City city;

    @Before
    public void setUp() {
        city = new City("Minsk");
    }

    @Test
    public void newCityShouldBeEmpty() {
        assertEquals("Minsk", city.getName());
        assertTrue(city.getPlaces().isEmpty());
    }

    @Test
    public void addPlaceShouldCreateInnerObjectBoundToCity() {
        City.Place place = city.addPlace("Nemiga", PlaceType.STREET, 1200);

        assertEquals(1, city.getPlaces().size());
        assertSame(place, city.getPlaces().get(0));
        assertSame(city, place.getCity());
        assertEquals("Nemiga", place.getPlaceName());
        assertEquals(PlaceType.STREET, place.getType());
        assertEquals(1200, place.getSize(), 0.0001);
    }

    @Test
    public void descriptionShouldContainTypeNameCityAndUnit() {
        City.Place square = city.addPlace("Oktyabrskaya", PlaceType.SQUARE, 38000);
        String text = square.getDescription();

        assertTrue(text.contains("Square 'Oktyabrskaya'"));
        assertTrue(text.contains("Minsk"));
        assertTrue(text.contains("m2"));
        assertEquals(text, square.toString());
    }

    @Test
    public void anonymousSubclassShouldOverrideDescription() {
        City.Place historic = city.new Place("Victory", PlaceType.SQUARE, 33000) {
            @Override
            public String getDescription() {
                return super.getDescription() + " [historic]";
            }
        };
        city.addPlace(historic);

        assertEquals(1, city.getPlaces().size());
        assertTrue(historic.getDescription().endsWith("[historic]"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldNotAddPlaceOfAnotherCity() {
        City other = new City("Brest");
        City.Place foreign = other.new Place("Sovetskaya", PlaceType.STREET, 900);
        city.addPlace(foreign);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void placesListShouldBeUnmodifiable() {
        city.getPlaces().add(city.new Place("X", PlaceType.AVENUE, 1));
    }

    @Test
    public void placeTypeShouldHaveTitleAndUnit() {
        assertEquals("Avenue", PlaceType.AVENUE.getTitle());
        assertEquals("m", PlaceType.AVENUE.getUnit());
        assertEquals("m", PlaceType.STREET.getUnit());
        assertEquals("m2", PlaceType.SQUARE.getUnit());
    }
}
