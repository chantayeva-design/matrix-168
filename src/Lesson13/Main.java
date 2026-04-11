package Lesson13;

import Mentor.CodeWars;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        Parent parent = new Parent("Elnur", 20);
        Parent parent2 = new Parent("Elnur", 20);

        System.out.println(parent.equals(parent2));
    }
}















