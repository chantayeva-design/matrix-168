package Mentor.Lesson14.task8;


import java.util.*;

public class

Main {
    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Ali", "IT", 5000));
        list.add(new Employee(2, "Aysel", "HR", 7000));
        list.add(new Employee(3, "Murad", "Finance", 4500));
        list.add(new Employee(4, "Leyla", "IT", 8000));

        // salary üzrə sıralama (Comparable)
        Collections.sort(list);

        System.out.println("Salary görə sıralama:");
        for (Employee e : list) {
            System.out.println(e);
        }

        // department üzrə sıralama (Comparator)
        Collections.sort(list, new DepartamentComparator());

        System.out.println("\nDepartment görə sıralama:");
        for (Employee e : list) {
            System.out.println(e);
        }


    }
}















