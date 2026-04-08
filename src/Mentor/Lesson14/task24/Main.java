package Mentor.Lesson14.task24;


import Mentor.Lesson14.task23.Laptop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class

Main {
    public static void main(String[] args) {

        List<String> words = Arrays.asList(
                "apple", "banana", "avocado", "cherry", "apricot", "melon");
        System.out.println("a ilə başlayanlar:");

        words.stream()
                .filter(w -> w.startsWith("a"))
                .forEach(System.out::println);

        }
    }
















