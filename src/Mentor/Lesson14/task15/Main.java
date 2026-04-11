package Mentor.Lesson14.task15;


import Mentor.Lesson14.task14.City;
import Mentor.Lesson14.task14.CityNameComparator;

import java.util.*;

public class

Main {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 10);
        map.put("banana", 5);
        map.put("orange", 8);


        Scanner sc = new Scanner(System.in);
        System.out.print("Məhsul adını daxil et: ");
        String product = sc.nextLine();


        if (map.containsKey(product)) {
            System.out.println("Stok sayı: " + map.get(product));
        } else {
            System.out.println("Məhsul tapılmadı");
        }


        }
    }
















