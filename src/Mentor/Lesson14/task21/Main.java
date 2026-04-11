package Mentor.Lesson14.task21;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class

Main {
    public static void main(String[] args) {
        Map<Integer, Student> map = new HashMap<>();

        map.put(1, new Student(1, "Aysel", 20));
        map.put(2, new Student(2, "Kamran", 22));
        map.put(3, new Student(3, "Leyla", 19));
        Scanner sc = new Scanner(System.in);
        System.out.print("ID daxil et: ");
        int id = sc.nextInt();

        if (map.containsKey(id)) {
            System.out.println(map.get(id));
        } else {
            System.out.println("Tələbə tapılmadı");
        }


        }
    }
















