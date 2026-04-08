package Mentor.Lesson14.task23;


import java.util.*;

public class

Main {
    public static void main(String[] args) {

        List<Laptop> laptops = new ArrayList<>();

        laptops.add(new Laptop("Dell", 16, 1200));
        laptops.add(new Laptop("HP", 8, 800));
        laptops.add(new Laptop("Dell", 8, 1000));
        laptops.add(new Laptop("Apple", 16, 2000));
        laptops.add(new Laptop("HP", 16, 1500));
        laptops.sort(
                Comparator.comparing((Laptop l) -> l.brand)
                        .thenComparing(l -> l.ram)
                        .thenComparing(l -> l.price));
        laptops.forEach(System.out::println);

        }
    }
















