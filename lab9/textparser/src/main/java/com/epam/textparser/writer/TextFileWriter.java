package com.epam.textparser.writer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.epam.textparser.exception.TextProcessingException;

public class TextFileWriter {

    /**
     * Записывает текст в файл в кодировке UTF-8 (недостающие папки создаются).
     */
    public void write(String filePath, String content) throws TextProcessingException {
        try {
            Path path = Paths.get(filePath);
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.write(path, content.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new TextProcessingException("Cannot write file: " + filePath, e);
        }
    }
}
