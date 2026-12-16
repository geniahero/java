/*Решить поставленную задачу двумя способами: при помощи функционального
интерфейса, написанного вами, и при помощи уже существующего в Java
функционального интерфейса. Вывести количество вхождений заданного слова
в тексте из файла в виде [слово1-2, слово2-3, слово3-0].
Дополнительно: с помощью лямбда-выражений вычислить факториал заданного числа;
конвертировать время из 12-часового формата в 24-часовой.*/

package com.epam.wordcount;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.epam.wordcount.exception.WordCountException;
import com.epam.wordcount.reader.TextFileReader;
import com.epam.wordcount.service.FactorialService;
import com.epam.wordcount.service.TimeConverter;
import com.epam.wordcount.service.WordCountService;

public class App {

    private static final String TEXT_FILE = "data/text.txt";
    private static final List<String> WORDS = Arrays.asList("java", "lambda", "stream", "python", "kotlin", "слово");
    private static final List<Integer> NUMBERS = Arrays.asList(0, 5, 10, 20, 25, -3);
    private static final List<String> TIMES =
            Arrays.asList("12:00:00AM", "07:05:45PM", "12:30 pm", "1:05 AM", "11:59:59 PM", "13:00 PM");

    public static void main(String[] args) {
        print(run(TEXT_FILE, WORDS));
        print(factorials(NUMBERS));
        print(times(TIMES));
    }

    static List<String> run(String filePath, List<String> words) {
        List<String> results = new ArrayList<>();
        try {
            String text = new TextFileReader().readText(filePath);
            WordCountService service = new WordCountService();
            results.add("Custom interface:   "
                    + service.formatWithCustom(text, words, WordCountService.CUSTOM_COUNTER));
            results.add("Standard interface: "
                    + service.formatWithStandard(text, words, WordCountService.STANDARD_COUNTER));
        } catch (WordCountException e) {
            results.add("Error: " + e.getMessage());
        }
        return results;
    }

    static List<String> factorials(List<Integer> numbers) {
        FactorialService service = new FactorialService();
        List<String> results = new ArrayList<>();
        for (Integer number : numbers) {
            try {
                results.add(number + "! = " + service.factorial(number));
            } catch (IllegalArgumentException e) {
                results.add(number + "! error: " + e.getMessage());
            }
        }
        return results;
    }

    static List<String> times(List<String> values) {
        TimeConverter converter = new TimeConverter();
        List<String> results = new ArrayList<>();
        for (String value : values) {
            try {
                results.add(value + " -> " + converter.convert(value));
            } catch (IllegalArgumentException e) {
                results.add(value + " -> error: " + e.getMessage());
            }
        }
        return results;
    }

    private static void print(List<String> lines) {
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
