import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        System.out.println("------Task 1-------");
//        System.out.print("Yoxlamaq uchun ededi daxil et:");
//
//        int n = scanner.nextInt();
//
//        if ((n & 1) == 0) {
//            System.out.println(n + " Cut ededdir");
//        } else
//            System.out.println(n + " Tek ededdir");
//
//
//        System.out.println("------Task 2-----");
//
//        char j = 'j';
//        char a = 'a';
//        char v = 'v';
//
//        System.out.println(("" + j + a + v + a).toUpperCase());
//        System.out.println("" + (char) (j - 32) + (char) (a - 32) + (char) (v - 32) + (char) (a - 32));

//        System.out.print("Nechenci aydir:");
//
//        int n = scanner.nextInt();
//
//        switch(n) {
//            case 12, 1, 2:
//                System.out.println("Qish ayidir.");
//                break;
//            case 3, 4, 5:
//                System.out.println("Yaz ayidir");
//                break;
//            case 6, 7, 8:
//                System.out.println("Yay ayidir");
//                break;
//            case 9, 10, 11:
//                System.out.println("Payiz ayidir");
//                break;
//            default:
//                System.out.println("Movcud deyil");
//                break;
//        }

//        System.out.println("------Sonuncu reqem--------");
//
//        System.out.println("Ededi daxil et:");
//
//        int n= scanner.nextInt();
//
//        int x = n%10;
//
//        System.out.println("Ededin sonuncu reqemi: " + x);


//        System.out.println("-------Calc-------");
//
//        System.out.println("Birinci ededi daxil et:");
//        int a = scanner.nextInt();
//
//        System.out.println("Ikinci ededi daxil et:");
//        int b = scanner.nextInt();

//        System.out.println("""
//                Emeliyyati sech:
//                1. +;
//                2. -;
//                3. *;
//                4. /;
//                """);
//        int i = scanner.nextInt();
//
//        switch (i){
//            case 1:
//                System.out.println(a + "+" + b + "=" + (a+b));
//                break;
//            case 2:
//                System.out.println(a + "-" + b + "=" + (a-b));
//                break;
//            case 3:
//                System.out.println(a + "*" + b + "=" + (a*b));
//                break;
//            case 4:
//                System.out.println(a + "*" + b + "=" + (a/b));
//                break;
//            default:
//                System.out.println("Bele emeliyyat movcud deyil");
//                break;
//        }

//        System.out.println("""
//        Emeliyyati sech:
//        + Toplama
//        - Chixma
//        * Vurma
//        / Bolme
//        """);
//
//        System.out.print("Emeliyyat daxil et: ");
//        char i = scanner.next().charAt(0);
//
//        switch (i) {
//            case '+':
//                System.out.println(a + " + " + b + " = " + (a + b));
//                break;
//            case '-':
//                System.out.println(a + " - " + b + " = " + (a - b));
//                break;
//            case '*':
//                System.out.println(a + " * " + b + " = " + (a * b));
//                break;
//            case '/':
//                    System.out.println(a + " / " + b + " = " + (a / b));
//                break;
//            default:
//                System.out.println("Bele emeliyyat movcud deyil");
//        }

        int sum = 0;
        for (int i = 0; i < 10; i++) {
            if (i % 3 == 0) {
                int f = 1;
                for (int j = 1; j <= i; j++) {
                    f *= j;
                }
                System.out.println(f);
            }
        }

    }

}


