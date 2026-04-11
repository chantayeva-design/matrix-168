package Mentor.Other;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Komissiya {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        int n = 20000;
        int qaliq = n;
        int xerclenmish = 0;
        double komissiya = 0;
        List<String> cards = new ArrayList<>();
        System.out.println("Kart nömrələrini daxil et. Bitirmək üçün 'q' yaz:");
        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("q")) {
                break;
            }

            cards.add(input); // List-ə əlavə et
            System.out.println("Kart əlavə olundu: " + input);
        }

        while (qaliq > 0) {
            System.out.println("Xerci daxil et:");
            int xerc = scanner.nextInt();

            xerclenmish += xerc;
            if (xerclenmish < 2000) {
                komissiya = 0;
            } else if (xerclenmish <= 10000) {
                if (cards.contains("OC")) {
                    komissiya = xerc * 0.025;
                } else if (cards.contains("AU")) {
                    komissiya = xerc * 0.02;
                } else if (cards.contains("VC")) {
                    komissiya = xerc * 0.03;
                } else {
                    komissiya = 0;
                }
            } else { // 10000-dən yuxarı
                komissiya = xerc * 0.06;
            }

            xerclenmish += komissiya;
            qaliq -= (xerc + komissiya);

            if (qaliq >= 0) {
                System.out.println("Kartda qalıq: " + qaliq);
                System.out.println("Bu əməliyyat üçün komissiya: " + komissiya);
            } else {
                System.out.println("Balans kifayət deyil!");
                break;



//            if (xerclenmish > 1500) {
//                komissiya = (double) xerc * 0.02;
//                System.out.println("Komissiya mebleghi:" + komissiya);
//            }
//            xerclenmish += komissiya;
//            qaliq -= (xerc + komissiya);
//            if (qaliq >= 0) {
//                System.out.println("Kartda qaliq:" + qaliq);
//            } else
//                break;
//            System.out.println("Xerclenmish " + xerclenmish);

            }


        }
    }


}

