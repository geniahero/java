package com.epam.railway.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.epam.railway.comparator.ComfortLevelComparator;
import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.Train;

public class TrainService {

    public int countPassengers(Train train) {
        return train.getCarriages().stream()
                .mapToInt(PassengerCarriage::getPassengers)
                .sum();
    }

    public int countLuggage(Train train) {
        return train.getCarriages().stream()
                .mapToInt(PassengerCarriage::getLuggage)
                .sum();
    }

    public List<PassengerCarriage> sortByComfort(Train train) {
        List<PassengerCarriage> sorted = new ArrayList<>(train.getCarriages());
        sorted.sort(new ComfortLevelComparator());
        return sorted;
    }

    public List<PassengerCarriage> findByPassengersRange(Train train, int min, int max) {
        return train.getCarriages().stream()
                .filter(c -> c.getPassengers() >= min && c.getPassengers() <= max)
                .collect(Collectors.toList());
    }
}
