package com.epam.finance.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.epam.finance.exception.StorageException;

public final class CsvCodec {

    private static final char DELIMITER = ',';
    private static final char QUOTE = '"';

    private CsvCodec() {
    }

    public static String encodeLine(List<String> fields) {
        return fields.stream().map(CsvCodec::encodeField).collect(Collectors.joining(String.valueOf(DELIMITER)));
    }

    private static String encodeField(String field) {
        String value = field == null ? "" : field;
        boolean needsQuotes = value.indexOf(DELIMITER) >= 0 || value.indexOf(QUOTE) >= 0
                || value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0 || !value.equals(value.trim());
        if (!needsQuotes) {
            return value;
        }
        return QUOTE + value.replace("\"", "\"\"") + QUOTE;
    }

    /**
     * @throws StorageException если в строке есть незакрытая или лишняя кавычка
     */
    public static List<String> decodeLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c != QUOTE) {
                    current.append(c);
                } else if (i + 1 < line.length() && line.charAt(i + 1) == QUOTE) {
                    current.append(QUOTE);
                    i++;
                } else {
                    inQuotes = false;
                }
            } else if (c == QUOTE) {
                if (current.length() > 0) {
                    throw new StorageException("Unexpected quote in CSV line: " + line);
                }
                inQuotes = true;
            } else if (c == DELIMITER) {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        if (inQuotes) {
            throw new StorageException("Unterminated quote in CSV line: " + line);
        }
        fields.add(current.toString());
        return fields;
    }
}
