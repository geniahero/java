package com.epam.railway.comparator;

import java.util.Comparator;

import com.epam.railway.entity.PassengerCarriage;

public class ComfortLevelComparator implements Comparator<PassengerCarriage> {

    @Override
    public int compare(PassengerCarriage first, PassengerCarriage second) {
        int result = Integer.compare(first.getComfortLevel().getWeight(),
                second.getComfortLevel().getWeight());
        if (result != 0) {
            return result;
        }
        return Long.compare(first.getId(), second.getId());
    }
}
