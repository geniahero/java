package com.epam.pharmacy.api;

import java.util.List;
import java.util.Optional;

import com.epam.pharmacy.entity.ActiveSubstance;
import com.epam.pharmacy.entity.enums.SubstanceStatus;

public interface SubstanceManagement {

    void addSubstance(ActiveSubstance substance);

    Optional<ActiveSubstance> findSubstance(String name);

    List<ActiveSubstance> getSubstances();

    void changeStatus(String name, SubstanceStatus status);

    void updateSubstance(String name, double amountMg, int toxicityIndex);

    String getSubstanceInfo(String name);
}
