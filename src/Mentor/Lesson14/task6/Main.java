package Mentor.Lesson14.task6;


import Mentor.Lesson14.task5.Calculator;

import java.util.HashMap;
import java.util.Map;

public class

Main {
    public static void main(String[] args) {
        //Map<String, Integer> yarat.
        //Açar kimi tələbə adı, dəyər kimi bal saxla.
        //Ən azı 5 məlumat əlavə et.
        //Sonra:
        //bütün map-i çap et
        //yalnız açarları çap et
        //yalnız dəyərləri çap et

        Map<String, Integer> students = new HashMap<>();

        students.put("Ali", 85);
        students.put("Aysel", 92);
        students.put("Murad", 78);
        students.put("Leyla", 88);
        students.put("Kamal", 95);

        // bütün map-i çap et
        System.out.println("Bütün Map:");
        System.out.println(students);

        // yalnız açarları çap et
        System.out.println("\nAçarlar:");
        for(String name : students.keySet()){
            System.out.println(name);
        }

        // yalnız dəyərləri çap et
        System.out.println("\nDəyərlər:");
        for(Integer score : students.values()){
            System.out.println(score);
        }







    }
}















