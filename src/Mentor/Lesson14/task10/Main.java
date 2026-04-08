package Mentor.Lesson14.task10;


import Mentor.Lesson14.task9.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class

Main {
    public static void main(String[] args) {

        List<Movie> list = new ArrayList<>();

        list.add(new Movie("Побег из Шоушенка", 9.3, 1994));
        list.add(new Movie("Крестный отец", 9.2, 1972));
        list.add(new Movie("Тёмный рыцарь", 9.1, 2008));
        list.add(new Movie("12 разгневанных мужчин", 9.0, 1957));
        list.add(new Movie("Список Шиндлера", 9.0, 1993));

        list.sort(
                Comparator
                        .comparing((Movie m) -> m.rating).reversed()
                        .thenComparing(m -> m.year)
        );

        for (Movie m : list) {
            System.out.println(m);
        }
    }
}















