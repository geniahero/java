package com.epam.textparser.reader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.epam.textparser.exception.TextProcessingException;

public class TextFileReader {

    /**
     * Читает весь текстовый файл в кодировке UTF-8.
     */
    public String read(String filePath) throws TextProcessingException {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new TextProcessingException("Cannot read file: " + filePath, e);
        }
    }
}
