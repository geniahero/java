package com.epam.city.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.epam.city.entity.enums.PlaceType;

public class City {

    private final String name;
    private final List<Place> places = new ArrayList<>();

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Place> getPlaces() {
        return Collections.unmodifiableList(places);
    }

    public Place addPlace(String placeName, PlaceType type, double size) {
        Place place = new Place(placeName, type, size);
        places.add(place);
        return place;
    }

    public void addPlace(Place place) {
        if (place.getCity() != this) {
            throw new IllegalArgumentException("Place belongs to another city: " + place.getCity().getName());
        }
        places.add(place);
    }

    public class Place {

        private final String placeName;
        private final PlaceType type;
        private final double size;

        public Place(String placeName, PlaceType type, double size) {
            this.placeName = placeName;
            this.type = type;
            this.size = size;
        }

        public String getPlaceName() {
            return placeName;
        }

        public PlaceType getType() {
            return type;
        }

        public double getSize() {
            return size;
        }

        public City getCity() {
            return City.this;
        }

        public String getDescription() {
            return type.getTitle() + " '" + placeName + "', " + name
                    + ", size: " + size + " " + type.getUnit();
        }

        @Override
        public String toString() {
            return getDescription();
        }
    }
}
