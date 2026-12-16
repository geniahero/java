package com.epam.railway.parser;

import com.epam.railway.entity.enums.CarriageType;

public class CarriageLineParser {

    public static final String DELIMITER = ";";

    private static final int TYPE = 0;
    private static final int ID = 1;
    private static final int MANUFACTURER = 2;
    private static final int YEAR = 3;
    private static final int TARE_WEIGHT = 4;
    private static final int MAX_SPEED = 5;
    private static final int CAPACITY = 6;
    private static final int PASSENGERS = 7;
    private static final int LUGGAGE = 8;
    private static final int EXTRA_FEATURE = 9;

    public CarriageParameters parse(String line) {
        String[] tokens = line.split(DELIMITER, -1);
        for (int i = 0; i < tokens.length; i++) {
            tokens[i] = tokens[i].trim();
        }
        CarriageType type = CarriageType.fromString(tokens[TYPE])
                .orElseThrow(() -> new IllegalArgumentException("Unknown carriage type: " + tokens[TYPE]));
        return new CarriageParameters(
                type,
                Long.parseLong(tokens[ID]),
                tokens[MANUFACTURER],
                Integer.parseInt(tokens[YEAR]),
                Double.parseDouble(tokens[TARE_WEIGHT]),
                Integer.parseInt(tokens[MAX_SPEED]),
                Integer.parseInt(tokens[CAPACITY]),
                Integer.parseInt(tokens[PASSENGERS]),
                Integer.parseInt(tokens[LUGGAGE]),
                Boolean.parseBoolean(tokens[EXTRA_FEATURE]));
    }
}
