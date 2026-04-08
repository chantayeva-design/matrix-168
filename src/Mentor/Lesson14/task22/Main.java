package Mentor.Lesson14.task22;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class

Main {
    public static void main(String[] args) {

        String text = "hello world";

        Map<Character, Integer> map = new HashMap<>();

        for (char c : text.toCharArray()) {

            if (c == ' ') continue; // boşluğu keç

            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        System.out.println(map);

        }
    }
















