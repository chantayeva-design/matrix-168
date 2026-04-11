package Mentor.Lesson14.task17;


import Mentor.Lesson14.task16.Teacher;

import java.util.*;

public class

Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Aysel", 20, 85.5));
        students.add(new Student("Kamran", 22, 90.0));
        students.add(new Student("Leyla", 19, 88.0));
        Map<String, Student> map = new HashMap<>();

        for (Student s : students) {
            map.put(s.name, s);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Tələbə adını daxil et: ");
        String name = sc.nextLine();

        if (map.containsKey(name)) {
            System.out.println(map.get(name));
        } else {
            System.out.println("Tələbə tapılmadı");
        }

        }
    }
















