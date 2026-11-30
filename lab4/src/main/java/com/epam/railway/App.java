/*Транспорт. Определить иерархию подвижного состава железнодорожного
транспорта. Создать пассажирский поезд. Подсчитать общую численность
пассажиров и багажа. Провести сортировку вагонов поезда на основе уровня
комфортности. Найти в поезде вагоны, соответствующие заданному диапазону
параметров числа пассажиров.*/

package com.epam.railway;

import com.epam.railway.entity.PassengerCarriage;
import com.epam.railway.factory.CoupeFactory;
import com.epam.railway.factory.LuxuryFactory;

public class App {
    public static void main(String[] args) {
        // Создаем фабрику купе
        CoupeFactory coupeFactory = new CoupeFactory();

        // Создаем купейный вагон (ID 1, ТВЗ, 2015 г, 50т, 160 км/ч, 36 мест, 20 пассажиров, 15 багажа, есть кондиционер)
        PassengerCarriage coupe = coupeFactory.createCarriage(1, "ТВЗ", 2015, 50.0, 160, 36, 20, 15, true);

        // Создаем фабрику люкса
        LuxuryFactory luxuryFactory = new LuxuryFactory();

        // Создаем вагон люкс (ID 2, Siemens, 2020 г, 60т, 200 км/ч, 18 мест, 10 пассажиров, 5 багажа, есть кондиционер)
        PassengerCarriage luxury = luxuryFactory.createCarriage(2, "Siemens", 2020, 60.0, 200, 18, 10, 5, true);

        // Выводим в консоль (пока используем System.out, логи подключим позже)
        System.out.println("Создан вагон 1: " + coupe);
        System.out.println("Создан вагон 2: " + luxury);
    }
}