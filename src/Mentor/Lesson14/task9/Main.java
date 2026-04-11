package Mentor.Lesson14.task9;


import Mentor.Lesson14.task8.DepartamentComparator;
import Mentor.Lesson14.task8.Employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class

Main {
    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();

        list.add(new Product(1, "Laptop", 5, 2500));
        list.add(new Product(2, "Mouse", 20, 30));
        list.add(new Product(3, "Keyboard", 15, 80));
        list.add(new Product(4, "Monitor", 7, 400));

        // name-ə görə sıralama
        list.sort(Comparator.comparing(p -> p.name));
        System.out.println("Name görə sıralama:");
        list.forEach(System.out::println);

        // price-a görə sıralama
        list.sort(Comparator.comparing(p -> p.price));
        System.out.println("\nPrice görə sıralama:");
        list.forEach(System.out::println);

        // quantity-yə görə sıralama
        list.sort(Comparator.comparing(p -> p.quantity));
        System.out.println("\nQuantity görə sıralama:");
        list.forEach(System.out::println);
     

    }
}















