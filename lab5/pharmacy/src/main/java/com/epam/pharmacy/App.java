/*Разработать проект управления процессами на основе создания и реализации
интерфейсов. Лекарственный препарат: добавить действующее вещество; рассчитать
дозировку; провести исследование вещества; изменить статус вещества (запрещенное,
по рецепту, разрешенное); получить и изменить информацию о действующем веществе.
Дополнительные возможности для Лекарства, Мази, Таблетки и Раствора.*/

package com.epam.pharmacy;

import java.time.LocalDate;

import com.epam.pharmacy.drug.Ointment;
import com.epam.pharmacy.drug.Solution;
import com.epam.pharmacy.drug.Tablet;
import com.epam.pharmacy.entity.ActiveSubstance;
import com.epam.pharmacy.entity.enums.SubstanceStatus;

public class App {

    public static void main(String[] args) {
        Tablet tablet = new Tablet("Aspirin", LocalDate.of(2030, 1, 1), 10, 1000, 20, true);
        tablet.addSubstance(new ActiveSubstance("Acetylsalicylic acid", 500, 2, SubstanceStatus.ALLOWED));

        System.out.println(tablet);
        System.out.println("Dose for 70 kg: " + tablet.calculateDose(70) + " mg");
        System.out.println("Research: " + tablet.research("Acetylsalicylic acid"));
        System.out.println("Split in 2: " + tablet.split(2));

        tablet.changeStatus("Acetylsalicylic acid", SubstanceStatus.PRESCRIPTION);
        System.out.println("Prescription required: " + tablet.isPrescriptionRequired());
        tablet.updateSubstance("Acetylsalicylic acid", 300, 3);
        System.out.println(tablet.getSubstanceInfo("Acetylsalicylic acid"));

        Ointment ointment = new Ointment("Hydrocortisone", LocalDate.of(2028, 6, 1), 1, 50, 30, 0.02);
        ointment.addSubstance(new ActiveSubstance("Hydrocortisone", 10, 4, SubstanceStatus.PRESCRIPTION));
        System.out.println("Ointment for 100 cm2: " + ointment.apply(100) + " g, left: " + ointment.getMassGrams() + " g");

        Solution solution = new Solution("Saline", LocalDate.of(2027, 3, 1), 5, 500, 100);
        solution.addSubstance(new ActiveSubstance("Sodium chloride", 900, 1, SubstanceStatus.ALLOWED));
        System.out.println("Concentration: " + solution.getConcentration() + " mg/ml");
        System.out.println("After dilution: " + solution.dilute(100) + " mg/ml");

        tablet.changeStatus("Acetylsalicylic acid", SubstanceStatus.BANNED);
        try {
            tablet.calculateDose(70);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
