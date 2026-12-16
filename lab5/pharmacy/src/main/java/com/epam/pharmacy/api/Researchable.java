package com.epam.pharmacy.api;

import com.epam.pharmacy.entity.ResearchReport;

public interface Researchable {

    ResearchReport research(String substanceName);
}
