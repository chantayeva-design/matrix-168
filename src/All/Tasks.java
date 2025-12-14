package All;

import java.util.Random;
import java.util.Scanner;

public class Tasks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        int[] fiboArray = new int[10];
//        fiboArray[0] = 0;
//        fiboArray[1] = 1;
//
//
//        for (int i = 2; i < fiboArray.length; i++) {
//            fiboArray[i] = fiboArray[i - 1] + fiboArray[i - 2];
//            System.out.println(fiboArray[i]);
//        }


        System.out.println("-----------Zer oyunu-------------");
        Random random = new Random();


        int sum1 = 0;
        int sum2 = 0;

        while (sum1 < 30 && sum2 < 30) {
            int oyunchu1 = random.nextInt(6) + 1;

            System.out.println("Oyunçu 1 atdı: " + oyunchu1);

            if (sum1 + oyunchu1 <= 30) {
                sum1 += oyunchu1;
                System.out.println("Xal: " + sum1);
            } else {
                System.out.println("Sayilmadi! (" + sum1 + " qalir)");
            }

            if (sum1 == 30) {
                System.out.println("Qalib: Oyunçu 1 (" + sum1 + " xal)");
                break;
            }

            System.out.println("------------------");

            int oyunchu2 = random.nextInt(6) + 1;

            System.out.println("Oyunchu 2 atdi: " + oyunchu2);

            if (sum2 + oyunchu2 <= 30) {
                sum2 += oyunchu2;
                System.out.println("Xal: " + sum2);
            } else {
                System.out.println("Sayilmadi! (" + sum2 + " qalir)");
            }

            if (sum2 == 30) {
                System.out.println("Qalib: Oyunçu 2 (" + sum2 + " xal)");
                break;
            }

            System.out.println("------------------");
        }


    }
}
