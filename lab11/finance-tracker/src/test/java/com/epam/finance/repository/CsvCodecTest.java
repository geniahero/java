package com.epam.finance.repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import com.epam.finance.exception.StorageException;

public class CsvCodecTest {

    @Test
    public void plainFieldsAreNotQuoted() {
        assertEquals("a,b,c", CsvCodec.encodeLine(Arrays.asList("a", "b", "c")));
    }

    @Test
    public void roundTripKeepsSpecialCharacters() {
        List<String> fields = Arrays.asList("a,b", "say \"hi\"", " padded ", "", "строка");
        assertEquals(fields, CsvCodec.decodeLine(CsvCodec.encodeLine(fields)));
    }

    @Test
    public void emptyLineGivesOneEmptyField() {
        assertEquals(Arrays.asList(""), CsvCodec.decodeLine(""));
    }

    @Test
    public void unterminatedQuoteIsRejected() {
        assertThrows(StorageException.class, () -> CsvCodec.decodeLine("a,\"b"));
    }

    @Test
    public void quoteInsideUnquotedFieldIsRejected() {
        assertThrows(StorageException.class, () -> CsvCodec.decodeLine("a,b\"c"));
    }
}
