package Mentor.Lesson7;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        Oyun fire = new Fire("Fire");
        Oyun water = new Water("Water");
        Oyun earth = new Earth("Earth");

        fire.attack(water);
        water.attack(earth);
        earth.attack(fire);


    }
}















