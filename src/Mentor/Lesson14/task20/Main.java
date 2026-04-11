package Mentor.Lesson14.task20;


import java.util.*;

public class

Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();

        people.add(new Person("Aysel", 20));
        people.add(new Person("Kamran", 17));
        people.add(new Person("Ali", 25));
        people.add(new Person("Leyla", 30));
        System.out.println("18-dən böyük olanlar:");

        people.stream()
                .filter(p -> p.age > 18)
                .forEach(System.out::println);
        System.out.println("\nAdı A ilə başlayanlar:");

        people.stream()
                .filter(p -> p.name.startsWith("A"))
                .forEach(System.out::println);
        Optional<Person> oldest = people.stream()
                .max(Comparator.comparingInt(p -> p.age));

        if (oldest.isPresent()) {
            System.out.println("\nƏn böyük yaş: " + oldest.get());
        }


        }
    }
















