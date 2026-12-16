package com.epam.railway.reader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.railway.exception.RailwayException;

public class DataReader {

    private static final Logger LOGGER = LogManager.getLogger();

    public List<String> readLines(String filePath) throws RailwayException {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath), StandardCharsets.UTF_8);
            LOGGER.info("File '{}' read, lines count: {}", filePath, lines.size());
            return lines;
        } catch (IOException e) {
            LOGGER.error("Cannot read file '{}'", filePath, e);
            throw new RailwayException("Cannot read file: " + filePath, e);
        }
    }
}
