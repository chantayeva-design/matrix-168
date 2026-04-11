package Mentor.Lesson14.task3;

import Mentor.Lesson14.task2.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class

Main {
    public static void main(String[] args) {
        List <Book> book= new ArrayList<>();
        book.add(new Book(1, "1984", 15.6));
        book.add(new Book(2, "1985", 15.8));
        book.add(new Book(1, "1986", 16.6));
        book.add(new Book(1, "1987", 17.6));
        Comparator<Book> comparator = Comparator.comparing(Book::getPrice);

        book.sort(comparator);

        System.out.println(book);
        book.sort(comparator.reversed());

        System.out.println(book);








    }
}















