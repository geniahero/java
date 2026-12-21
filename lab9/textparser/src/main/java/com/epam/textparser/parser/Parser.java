package com.epam.textparser.parser;

import com.epam.textparser.entity.TextComponent;

/**
 * Разбирает строку в часть текста. Парсеры образуют цепочку:
 * текст -> абзацы -> предложения -> лексемы -> слова, знаки препинания, символы.
 */
public interface Parser<T extends TextComponent> {

    T parse(String source);
}
