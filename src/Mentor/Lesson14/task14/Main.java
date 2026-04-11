package Mentor.Lesson14.task14;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class

Main {
    public static void main(String[] args) {
        List<City> cities = new ArrayList<>();

        cities.add(new City("Baku", 2300000));
        cities.add(new City("Ganja", 335000));
        cities.add(new City("Sumqayit", 345000));
        cities.add(new City("Sheki", 68000));

        // population görə sıralama (Comparable)
        Collections.sort(cities);

        System.out.println("Population görə sıralama:");
        for (City c : cities) {
            System.out.println(c);
        }

        // name görə sıralama (Comparator)
        Collections.sort(cities, new CityNameComparator());

        System.out.println("Name görə sıralama:");
        for (City c : cities) {
            System.out.println(c);
        }



        }
    }
















