package Mentor.Lesson14.task13;


import java.util.*;

public class

Main {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(13);
        list.add(11);
        list.add(14);
        list.add(135);
        list.add(16);
        list.add(17);
        list.add(20);

        System.out.println("Cüt ədədlər:");
        list.forEach(n -> {
            if (n % 2 == 0) {
                System.out.println(n);
            }
        });

        System.out.println("Tək ədədlər:");
        list.forEach(n -> {
            if (n % 2 != 0) {
                System.out.println(n);
            }
        });

        System.out.println("10-dan böyük ədədlər:");
        list.forEach(n -> {
            if (n > 10) {
                System.out.println(n);
            }
        });

        }
    }
















