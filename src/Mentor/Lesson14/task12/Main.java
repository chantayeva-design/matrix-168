package Mentor.Lesson14.task12;


import Mentor.Lesson14.task11.StringTransformer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class

Main {
    public static void main(String[] args) {

        Map<String, List<Integer>> students = new HashMap<>();

        students.put("Ali", Arrays.asList(78, 85, 90));
        students.put("Aysel", Arrays.asList(88, 92, 79));
        students.put("Murad", Arrays.asList(70, 75, 80));

        for (String name : students.keySet()) {

            List<Integer> grades = students.get(name);

            int sum = 0;

            for (int grade : grades) {
                sum += grade;
            }

            double average = (double) sum / grades.size();

            System.out.println(name + " orta bal = " + average);
        }
    }
}















