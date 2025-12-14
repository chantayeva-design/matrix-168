import java.util.Scanner;

public class Mentor {
    public static void main(String[] args) {

        Scanner scaner = new Scanner(System.in);


        int n = 2000;
        int qaliq = n;
        int xerclenmish = 0;
        double komissiya = 0;

        while (qaliq > 0) {
            System.out.println("Xerci daxil et:");
            int xerc = scaner.nextInt();
//            qaliq -= xerc;
            xerclenmish += xerc;

            if (xerclenmish > 1500) {
                komissiya = (double) xerc * 0.02;
                System.out.println("Komissiya mebleghi:" + komissiya);
            }
            xerclenmish+=komissiya;
            qaliq -= (xerc + komissiya);
            if (qaliq >= 0) {
                System.out.println("Kartda qaliq:" + qaliq);
            } else
                break;
            System.out.println("Xerclenmish " + xerclenmish);

        }


    }

}
