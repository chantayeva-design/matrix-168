package Mentor.Lesson14.task4;



import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class

Main {
    public static void main(String[] args) {
        List <String> adlar = new ArrayList<>();
         adlar.add("Aynur");
         adlar.add("Eldar");
         adlar.add("Elmeddin");
         adlar.add("Seyfeddin");
         adlar.add("Ayxan");
         adlar.add("Elxan");


        adlar.forEach(ad -> System.out.println(ad));
        System.out.println("-------------");

        adlar.stream().filter(ad -> ad.length() > 5).forEach(System.out::println);








    }
}















