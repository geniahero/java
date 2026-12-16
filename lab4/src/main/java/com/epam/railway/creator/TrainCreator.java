package com.epam.railway.creator;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.entity.Train;
import com.epam.railway.factory.CarriageFactory;
import com.epam.railway.parser.CarriageLineParser;
import com.epam.railway.parser.CarriageParameters;
import com.epam.railway.validator.CarriageLineValidator;

public class TrainCreator {

    private static final Logger LOGGER = LogManager.getLogger();

    private final CarriageLineValidator validator = new CarriageLineValidator();
    private final CarriageLineParser parser = new CarriageLineParser();

    public Train createTrain(String trainName, List<String> lines) {
        Train train = new Train(trainName);
        for (String line : lines) {
            if (!validator.isValid(line)) {
                LOGGER.warn("Invalid carriage data skipped: '{}'", line);
                continue;
            }
            CarriageParameters p = parser.parse(line);
            PassengerCarriage carriage = CarriageFactory.getFactory(p.getType()).createCarriage(
                    p.getId(), p.getManufacturer(), p.getYear(), p.getTareWeight(), p.getMaxSpeed(),
                    p.getCapacity(), p.getPassengers(), p.getLuggage(), p.isExtraFeature());
            train.addCarriage(carriage);
            LOGGER.debug("Carriage created: {}", carriage);
        }
        LOGGER.info("Train '{}' created, carriages: {}", trainName, train.getCarriages().size());
        return train;
    }
}
