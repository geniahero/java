package com.epam.wordcount.function;

/**
 * Собственный функциональный интерфейс: считает вхождения слова в тексте.
 */
@FunctionalInterface
public interface WordCounter {

    /**
     * @param text текст
     * @param word искомое слово
     * @return количество вхождений слова
     */
    int count(String text, String word);
}
