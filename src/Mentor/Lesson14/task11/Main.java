package Mentor.Lesson14.task11;


import Mentor.Lesson14.task10.Movie;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class

Main {
    public static void main(String[] args) {

        String text = "Java is powerful";

        // böyük hərflər
        StringTransformer upper = String::toUpperCase;

        // kiçik hərflər
        StringTransformer lower = String::toLowerCase;

        // tərsinə çevirmək
        StringTransformer reverse = t -> new StringBuilder(t).reverse().toString();

        System.out.println(upper.transform(text));
        System.out.println(lower.transform(text));
        System.out.println(reverse.transform(text));
    }
}















