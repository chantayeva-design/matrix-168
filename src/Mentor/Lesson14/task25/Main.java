package Mentor.Lesson14.task25;


import java.util.Arrays;
import java.util.List;

public class

Main {
    public static void main(String[] args) {

        double originalPrice = 500;

        // 10% endirim
        DiscountCalculator tenPercent = price -> price * 0.9;

        // 20% endirim
        DiscountCalculator twentyPercent = price -> price * 0.8;

        // 50 manat çıxılma
        DiscountCalculator minusFifty = price -> price - 50;

        // Nəticələri yoxla
        System.out.println("Original qiymət: " + originalPrice);
        System.out.println("10% endirim: " + tenPercent.apply(originalPrice));
        System.out.println("20% endirim: " + twentyPercent.apply(originalPrice));
        System.out.println("50 manat çıxılma: " + minusFifty.apply(originalPrice));


        }
    }
















