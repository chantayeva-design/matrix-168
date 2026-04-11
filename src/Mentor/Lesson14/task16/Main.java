package Mentor.Lesson14.task16;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class

Main {
    public static void main(String[] args) {
        List<Teacher> teachers = new ArrayList<>();

        teachers.add(new Teacher("Aysel", "Math", 3));
        teachers.add(new Teacher("Kamran", "Physics", 7));
        teachers.add(new Teacher("Leyla", "Biology", 10));
        teachers.add(new Teacher("Murad", "Chemistry", 4));
        teachers.sort((t1, t2) -> t1.experienceYear - t2.experienceYear);
        teachers.stream()
                .filter(t -> t.experienceYear > 5)
                .forEach(System.out::println);


        }
    }
















