package Mentor;

import java.util.ArrayList;
import java.util.List;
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
        for (int i = 1; i <= repeat; i++) {
            if (repeat > 0) {
                result += string;
            }
        }
        return result;

    }

    public static String numberToString(int num) {
        return (num + ""); // Return a string of the number here!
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


    //lesson 3
    public static String noSpace(final String x) {

        return x.replace(" ", "");
    }

    public static String convert(boolean b) {
        return String.valueOf(b);
    }

    public static String greet(String name) {
        return "Hello, " + name + " how are you doing today?";
    }

    //lesson 4

    public static int liters(double time) {

        return (int) (Math.floor(time * 0.5));
    }


    public static Integer basicMath(String op, int v1, int v2) {
        switch (op) {
            case "+":
                return v1 + v2;
            case "-":
                return v1 - v2;
            case "*":
                return v1 * v2;
            case "/":
                if (v2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return v1 / v2;
            default:
                throw new IllegalArgumentException("Unknown operation: " + op);
        }
    }


    public static double sum(double[] numbers) {

        if (numbers == null) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }


    public static int century(int number) {
        int centry = (number + 99) / 100;
        return centry;
    }


    static String word(String str) {
        String newStr = "";
        for (int i = 0; i < str.length(); i++) {
            char s = str.charAt(i);
            if (s != 'a' && s != 'e' && s != 'i' && s != 'u' && s != 'ə' && s != ' ') {
                newStr += s;
            }
        }
        return newStr;
    }


    public static int squareDigits(int n) {
        String sum = "";
        int reqem;

        while (n > 0) {
            reqem = n % 10;
            n /= 10;
            sum = (reqem * reqem) + sum;
        }
        return Integer.parseInt(sum);
    }


    //lesson 5

    public static int sortDesc(final int num) {
        int[] count = new int[10];
        int n = num;

        while (n > 0) {
            int digit = n % 10;
            count[digit]++;
            n /= 10;
        }
        int result = 0;
        for (int i = 9; i >= 0; i--) {
            while (count[i] > 0) {
                result = result * 10 + i;
                count[i]--;
            }
        }
        return result;
    }


    public static String highAndLow(String numbers) {
        String[] parts = numbers.split(" ");
        int min = Integer.parseInt(parts[0]);
        int max = Integer.parseInt(parts[0]);

        for (int i = 1; i < parts.length; i++) {
            int n = Integer.parseInt(parts[i]);

            if (n > max) max = n;
            if (n < min) min = n;
        }

        return max + " " + min;
    }


    public static boolean isSquare(int n) {
        int number = (int) Math.sqrt(n);
        if (n < 0) {
            return false;
        }

        if (number * number == n) {
            return true;
        } else {
            return false;
        }
    }



    public static List<Object> filterList(final List<Object> list) {
        List<Object> result = new ArrayList<>();
        for (Object item : list) {
            if (item instanceof Integer) {
                result.add(item);
            }
        }

        return result;
    }

    public static String getMiddle(String word) {
        if (word.length()%2==0){
            return word.substring(word.length() / 2 - 1, word.length() / 2 + 1);
        }else {
            return word.substring(word.length() / 2, word.length() / 2 + 1);
        }
    }

    public static boolean getXO (String str) {
        int countX = 0;
        int countO=0;
        for (int i = 0; i < str.length(); i++) {
            char s = str.charAt(i);
            if (str.charAt(i)=='X'||str.charAt(i)=='x'){
                countX++;
            }
            if (str.charAt(i)=='O'||str.charAt(i)=='o'){
                countO++;
            }
        }
        if (countX==countO){
            return true;
        }else {
            return false;
        }
    }
//----------------lesson9------------------
    //Task1
    public static long sumTwoSmallestNumbers(long[] numbers) {
        long min;
        long min1;

        if (numbers[0] < numbers[1]) {
            min = numbers[0];
            min1 = numbers[1];
        } else {
            min = numbers[1];
            min1 = numbers[0];
        }

        for (int i = 2; i < numbers.length; i++) {

            if (numbers[i] < min) {
                min1 = min;
                min = numbers[i];
            } else if (numbers[i] < min1) {
                min1 = numbers[i];
            }
        }

        return min + min1;
    }
        //Task2
        public static int findShort(String s){
            String[] words = s.split(" ");
            int minLength = words[0].length();

            for (int i = 1; i < words.length; i++) {
                if (words[i].length() < minLength) {
                    minLength = words[i].length();
                }
            }

            return minLength;
        }
            //Task3
            public static boolean solution(String str, String ending) {
                if(str.length() >= ending.length()){
                    if(str.substring(str.length()-ending.length()).equals(ending)) return true;

                }else{
                    return false;
                }
                return false;
            }

    }
