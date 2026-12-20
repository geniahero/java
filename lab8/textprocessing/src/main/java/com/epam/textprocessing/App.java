/*Решить задачи, используя методы класса String и возможности интерфейса Stream.
Обязательно использовать регулярные выражения.
а) Удалить из текста его часть, заключенную между двумя символами, которые вводятся.
б) Найти в заданном телефонном номере подстроку максимальной длины, соответствующую
слову из словаря (2 - ABC, 3 - DEF, 4 - GHI, 5 - JKL, 6 - MNO, 7 - PQRS, 8 - TUV, 9 - WXYZ).*/

package com.epam.textprocessing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.epam.textprocessing.service.PhoneWordFinder;
import com.epam.textprocessing.service.TextCleaner;

public class App {

    private static final String TEXT = "Завтра (в понедельник) [вечером] я зайду в магазин по дороге домой.";
    private static final String PHONE = "+375 (43) 642-43-76";
    private static final List<String> DICTIONARY = Arrays.asList("CALL", "JAVA", "HOME", "GENIA", "HELP", "HELLO", "HERO", "GAPPER", "WORLD");

    public static void main(String[] args) {
        for (String line : run()) {
            System.out.println(line);
        }
    }

    static List<String> run() {
        List<String> lines = new ArrayList<>();
        TextCleaner cleaner = new TextCleaner();
        lines.add("Text: " + TEXT);
        lines.add("String, '(' ')': " + cleaner.removeBetweenWithString(TEXT, '(', ')'));
        lines.add("Stream, '(' ')': " + cleaner.removeBetweenWithStream(TEXT, '(', ')'));
        lines.add("String, '[' ']': " + cleaner.removeBetweenWithString(TEXT, '[', ']'));
        lines.add("Stream, '[' ']': " + cleaner.removeBetweenWithStream(TEXT, '[', ']'));

        PhoneWordFinder finder = new PhoneWordFinder();
        lines.add("Phone: " + PHONE + ", dictionary: " + DICTIONARY);
        lines.add("String: " + finder.findLongestWithString(PHONE, DICTIONARY).map(Object::toString).orElse("not found"));
        lines.add("Stream: " + finder.findLongestWithStream(PHONE, DICTIONARY).map(Object::toString).orElse("not found"));
        return lines;
    }
}
