package com.epam.railway.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Train {

    private final String name;
    private final List<PassengerCarriage> carriages = new ArrayList<>();

    public Train(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<PassengerCarriage> getCarriages() {
        return Collections.unmodifiableList(carriages);
    }

    public void addCarriage(PassengerCarriage carriage) {
        carriages.add(carriage);
    }

    public boolean removeCarriage(PassengerCarriage carriage) {
        return carriages.remove(carriage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Train train = (Train) o;
        return Objects.equals(name, train.name) && carriages.equals(train.carriages);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, carriages);
    }

    @Override
    public String toString() {
        return "Train{name='" + name + "', carriages=" + carriages + '}';
    }
}
