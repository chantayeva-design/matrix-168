package Lesson28;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("Zəhra", 25));
        customers.add(new Customer("Ali", 22));
        customers.add(new Customer("Ali", 30));
        customers.add(new Customer("Vəli", 28));
        customers.add(new Customer("Sevinc", 29));
        System.out.println("İlkin siyahı:");
        customers.forEach(System.out::println);
        Collections.sort(customers);
        System.out.println("Sort edenden sonra" + customers);




//        customers.sort((c1, c2) -> {
//            int nameCompare = c1.getName().compareTo(c2.getName());
//            if (nameCompare != 0) return nameCompare;
//            return Integer.compare(c1.getAge(), c2.getAge());
//        });

//        customers.sort(Comparator.comparing(Customer::getName).thenComparingInt(Customer::getAge));
//
//        System.out.println("\nSort edəndən sonra:");
//        customers.forEach(System.out::println);




    }
}















