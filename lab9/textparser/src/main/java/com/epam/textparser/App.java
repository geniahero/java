/*Создать программу обработки текста учебника по программированию с использованием
классов: Символ, Слово, Предложение, Абзац, Лексема, Знак препинания и др.

Во всех задачах с формированием текста заменять табуляции и последовательности
пробелов одним пробелом. 
Предварительно текст следует разобрать на составные части.
Слова текста, начинающиеся с гласных букв, рассортировать в алфавитном порядке
по первой согласной букве слова. 
Исходный текст берется из файла, результат
записывается в файл.*/

package com.epam.textparser;

import com.epam.textparser.exception.TextProcessingException;
import com.epam.textparser.service.TextProcessor;

public class App {

    private static final String DEFAULT_INPUT = "java/lab9/textparser/data/input.txt";
    private static final String DEFAULT_OUTPUT = "java/lab9/textparser/data/output.txt";

    public static void main(String[] args) {
        String input = args.length > 0 ? args[0] : DEFAULT_INPUT;
        String output = args.length > 1 ? args[1] : DEFAULT_OUTPUT;
        System.out.println(run(input, output));
    }

    static String run(String inputPath, String outputPath) {
        try {
            int count = new TextProcessor().process(inputPath, outputPath).size();
            return "Words written: " + count + ", result file: " + outputPath;
        } catch (TextProcessingException e) {
            return "Error: " + e.getMessage();
        }
    }
}
