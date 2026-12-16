/*Создать класс City с внутренним классом, с помощью объектов которого
можно хранить информацию о проспектах, улицах, площадях.
Использовать внутренний класс и продемонстрировать использование
анонимного класса.*/

package com.epam.city;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.epam.city.entity.City;
import com.epam.city.entity.enums.PlaceType;

public class App {

    public static void main(String[] args) {
        City city = new City("Minsk");

        city.addPlace("Independence", PlaceType.AVENUE, 15000);
        city.addPlace("Nemiga", PlaceType.STREET, 1200);
        city.addPlace("Oktyabrskaya", PlaceType.SQUARE, 38000);

        City.Place historic = city.new Place("Victory", PlaceType.SQUARE, 33000) {
            @Override
            public String getDescription() {
                return super.getDescription() + " [historic]";
            }
        };
        city.addPlace(historic);

        Comparator<City.Place> byName = new Comparator<City.Place>() {
            @Override
            public int compare(City.Place first, City.Place second) {
                return first.getPlaceName().compareTo(second.getPlaceName());
            }
        };

        List<City.Place> sorted = new ArrayList<>(city.getPlaces());
        sorted.sort(byName);

        System.out.println("City: " + city.getName());
        for (City.Place place : sorted) {
            System.out.println(place);
        }
    }
}
