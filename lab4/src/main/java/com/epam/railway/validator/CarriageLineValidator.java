package com.epam.railway.validator;

import java.time.Year;

import com.epam.railway.entity.enums.CarriageType;
import com.epam.railway.parser.CarriageLineParser;

public class CarriageLineValidator {

    private static final int FIELDS_COUNT = 10;
    private static final int MIN_YEAR = 1900;
    private static final double MAX_TARE_WEIGHT = 100.0;
    private static final int MAX_SPEED = 400;
    private static final int MAX_CAPACITY = 200;
    private static final int MAX_LUGGAGE = 1000;

    public boolean isValid(String line) {
        if (line == null || line.trim().isEmpty()) {
            return false;
        }
        String[] t = line.split(CarriageLineParser.DELIMITER, -1);
        if (t.length != FIELDS_COUNT) {
            return false;
        }
        for (int i = 0; i < t.length; i++) {
            t[i] = t[i].trim();
        }
        return CarriageType.fromString(t[0]).isPresent()
                && isLongInRange(t[1], 1, Long.MAX_VALUE)
                && !t[2].isEmpty()
                && isIntInRange(t[3], MIN_YEAR, Year.now().getValue())
                && isDoubleInRange(t[4], MAX_TARE_WEIGHT)
                && isIntInRange(t[5], 1, MAX_SPEED)
                && isIntInRange(t[6], 1, MAX_CAPACITY)
                && isIntInRange(t[7], 0, Integer.parseInt(t[6]))
                && isIntInRange(t[8], 0, MAX_LUGGAGE)
                && isBoolean(t[9]);
    }

    private boolean isLongInRange(String value, long min, long max) {
        try {
            long number = Long.parseLong(value);
            return number >= min && number <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isIntInRange(String value, int min, int max) {
        try {
            int number = Integer.parseInt(value);
            return number >= min && number <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isDoubleInRange(String value, double max) {
        try {
            double number = Double.parseDouble(value);
            return number > 0 && number <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isBoolean(String value) {
        return "true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value);
    }
}
