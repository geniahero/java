package com.epam.textparser.service;

import java.util.List;

import com.epam.textparser.entity.Text;
import com.epam.textparser.entity.Word;
import com.epam.textparser.exception.TextProcessingException;
import com.epam.textparser.parser.Parser;
import com.epam.textparser.parser.TextParser;
import com.epam.textparser.reader.TextFileReader;
import com.epam.textparser.writer.TextFileWriter;

/**
 * Читает текст из файла, разбирает на части, сортирует слова и записывает результат в файл.
 */
public class TextProcessor {

    private final TextFileReader reader;
    private final TextFileWriter writer;
    private final Parser<Text> parser;
    private final WordService wordService;

    public TextProcessor() {
        this(new TextFileReader(), new TextFileWriter(), new TextParser(), new WordService());
    }

    public TextProcessor(TextFileReader reader, TextFileWriter writer,
                         Parser<Text> parser, WordService wordService) {
        this.reader = reader;
        this.writer = writer;
        this.parser = parser;
        this.wordService = wordService;
    }

    /**
     * @return слова, записанные в результат
     */
    public List<Word> process(String inputPath, String outputPath) throws TextProcessingException {
        Text text = parser.parse(reader.read(inputPath));
        List<Word> words = wordService.sortVowelWords(text);
        writer.write(outputPath, wordService.format(words));
        return words;
    }
}
