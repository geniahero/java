package com.epam.wordcount.reader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.epam.wordcount.exception.WordCountException;

public class TextFileReader {

    /**
     * Читает весь текстовый файл в кодировке UTF-8.
     *
     * @throws WordCountException если файл не найден или не читается
     */
    public String readText(String filePath) throws WordCountException {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new WordCountException("Cannot read file: " + filePath, e);
        }
    }
}
