package Mentor.Lesson14.task19;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class

Main {
    public static void main(String[] args) {
        Map<String, String> countries = new HashMap<>();

        countries.put("Azerbaijan", "Baku");
        countries.put("Turkey", "Ankara");
        countries.put("Germany", "Berlin");
        countries.put("France", "Paris");
        System.out.println("Ölkələr:");
        for (String country : countries.keySet()) {
            System.out.println(country);
        }
        System.out.println("\nPaytaxtlar:");
        for (String capital : countries.values()) {
            System.out.println(capital);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("\nÖlkə adı daxil et: ");
        String input = sc.nextLine();

        if (countries.containsKey(input)) {
            System.out.println("Paytaxt: " + countries.get(input));
        } else {
            System.out.println("Ölkə tapılmadı");
        }

        }
    }
















