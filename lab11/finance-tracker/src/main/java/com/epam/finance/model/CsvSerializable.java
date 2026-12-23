package com.epam.finance.model;

import java.util.List;


public interface CsvSerializable {

    List<String> toCsvFields();
}
