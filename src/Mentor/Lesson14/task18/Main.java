package Mentor.Lesson14.task18;


import java.util.HashMap;
import java.util.Scanner;

public class

Main {
    public static void main(String[] args) {
        int num = 8;

        // müsbətdir?
        NumberChecker isPositive = n -> n > 0;

        // mənfidir?
        NumberChecker isNegative = n -> n < 0;

        // cütdür?
        NumberChecker isEven = n -> n % 2 == 0;

        // 10-dan böyükdür?
        NumberChecker isGreaterThan10 = n -> n > 10;

        System.out.println("Müsbətdir: " + isPositive.check(num));
        System.out.println("Mənfidir: " + isNegative.check(num));
        System.out.println("Cütdür: " + isEven.check(num));
        System.out.println("10-dan böyükdür: " + isGreaterThan10.check(num));

        }
    }
















