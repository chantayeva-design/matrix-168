import java.util.Scanner;

public class CodeWars {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CodeWars codeWars = new CodeWars();

//        System.out.println(codeWars.multiply(3.5,5.5));
//        int n = scanner.nextInt();
//
//        if (n % 2 == 0) {
//            System.out.println("Even");
//        } else
//            System.out.println("Odd");

        int x = scanner.nextInt();


    }

    //    public  Double multiply(Double a, Double b) {
//        return a * b;
//    }
//    public  String solution(String str) {
//        String reversed = "";
//        for (int i = str.length() - 1; i >= 0; i--) {
//            reversed += str.charAt(i);
//        }
//        return reversed;
//    }

//public
//if (x<0){
//        return x;
//    }else{
//        return(x*(-1));
//    }

    public static String boolToWord(boolean b) {
        if (b) {
            return "Yes";
        } else {
            return "No";
        }
    }

    public static int opposite(int number) {
        return ((-1) * number);
    }

    public static void _if(Boolean bool, Runnable func1, Runnable func2) {
        if (bool != null && bool) {
            func1.run();
        } else {
            func2.run();
        }
    }

    public static String solution(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    public static int squareSum(int[] n) {
        int sum = 0;
        for (int i = 0; i < n.length; i++) {
            sum += n[i] * n[i];
        }
        return sum;
    }

    //--------------------Ev tapşırığı № 2----------------------

    public static int findSmallestInt(int[] args) {
        int min = args[0];
        for (int i = 0; i < args.length; i++) {
            if (args[i] < min) {
                min = args[i];
            }
        }

        return min;
    }
    public static String repeatStr(final int repeat, final String string) {
        String result = "";
        for(int i=1; i<=repeat; i++){
            if (repeat>0){
                result+=string;
            }
        }
        return result;

    }

    public static String numberToString(int num) {
        return (num +""); // Return a string of the number here!
    }

    public static int stringToNumber(String str) {
        int n = Integer.valueOf(str);
        return n;
    }

    public static int countSheeps(Boolean[] arrayOfSheeps) {
        int count = 0;

        for (int i = 0; i < arrayOfSheeps.length; i++) {
            if ((arrayOfSheeps[i] != null) && (arrayOfSheeps[i])) {
                count++;
            }
        }
        return count;
    }

    public static String remove(String str) {
        if (str.length() == 2) {
            return "";
        }
        return str.substring(1, str.length() - 1);
    }


    //lesson 4
    public static String noSpace(final String x) {

        return x.replace(" ","");
    }
    public static String convert(boolean b) {
        return String.valueOf(b);
    }
    public static String greet(String name)
    {
        return "Hello, " + name + " how are you doing today?";
    }

}
