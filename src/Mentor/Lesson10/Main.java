package Mentor.Lesson10;

import java.util.Scanner;

public class

Main {
    public static boolean isPalindrome(String word) {

        StringBuilder sb = new StringBuilder();

        for (int i = word.length() - 1; i >= 0; i--) {
            sb.append(word.charAt(i));
        }
        boolean result = word.contentEquals(sb);
        if (result) {
            System.out.println(word + " palindromdur.");
        } else {
            System.out.println(word + " palindrom deyil.");
        }
        return result;
    }

    public static void countWords(String sentence) {

        if (sentence == null || sentence.trim().isEmpty()) {
            return;
        }
        System.out.println(sentence.trim().split("\\s+").length);
    }


    public static boolean isAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            System.out.println("Anagram deyil!");
            return false;
        }

        StringBuilder sb = new StringBuilder(s2);


        for (int i = 0; i < s1.length(); i++) {

            char c = s1.charAt(i);
            int index = sb.indexOf(String.valueOf(c));

            if (index == -1) {
                System.out.println("Anagram deyil!");
                return false;
            }

            sb.deleteCharAt(index);
        }
        System.out.println("Anaqramdir");

        return sb.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//Customer customer = new Customer("knk,n,", "nnnndvd");
//Book book = new Book("kjdnl", "hkdjkc", 52.2);
//Book book1 = new Book("kjdnl", "hkdjkc", 52.2);
//Book book2 = new Book("kjdnl", "hkdjkc", 52.2);
//Book[] books = {book,book1,book2};
//Order order = new Order(customer,books);
//
//order.printOrderDetails();


        isPalindrome("MADAM");
        isAnagram("hello", "eh");
        countWords("Hello world");

        while (true) {
            System.out.println("""
                    Siyahida gosterilen mehsullardan birini sechin:
                    1.RED_MEAT
                    2.POULTRY
                    3.SEAFOOD
                    4.Exit
                    """);
            int sechim = scanner.nextInt();

            switch (sechim) {
                case 1:
                    System.out.println("Cheki daxil et: ");
                    int meatCheki = scanner.nextInt();
                    if (meatCheki > Meals.RED_MEAT.getWeight()) {
                        throw new MeatWeightException("Cheki choxdur");
                    }
                    break;
                case 2:
                    System.out.println("Cheki daxil et: ");
                    int poultryCheki = scanner.nextInt();
                    if (poultryCheki > Meals.POULTRY.getWeight()) {
                        throw new MeatWeightException("Cheki choxdur");
                    }
                    break;
                case 3:
                    System.out.println("Cheki daxil et: ");
                    int cheki = scanner.nextInt();
                    if (cheki > Meals.SEAFOOD.getWeight()) {
                        throw new MeatWeightException("Cheki choxdur");
                    }
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Bele sechim movcud deyil");
            }

        }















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

//        System.out.println("----------Lesson 4---------");

//        int sum = 0;
//        for (int i = 0; i < 10; i++) {
//            if (i % 3 == 0) {
//                int f = 1;
//                for (int j = 1; j <= i; j++) {
//                    f *= j;
//                }
//                System.out.println(f);
//            }
//        }


//        System.out.println("Sade ededler");
//
//        int n = scanner.nextInt();
//
//        for (int i = 2; i <= n; i++) {
//            boolean sade = true;
//            for (int j = 2; j <= i / 2; j++) {
//                if (i % j == 0) {
//                    sade = false;
//                    break;
//                }
//            }
//            if (sade) {
//                System.out.print(i + " ");
//            }
//        }


//        System.out.println("Murekkeb ededler");
//        int n = scanner.nextInt();
//        for (int i = 2; i <= n; i++) {
//            boolean murekkeb = false;
//            for (int j = 2; j <= i / 2; j++) {
//                if (i % j == 0) {
//                    murekkeb = true;
//                    break;
//                }
//            }
//            if (murekkeb) System.out.print(i + " ");
//        }


//        System.out.println("3-e bolunen murekkeb ededlerin factoriali");
//        int n = scanner.nextInt();
//
//        for (int i = 2; i <= n; i++) {
//
//            boolean murekkeb = false;
//
//            for (int j = 2; j <= i / 2; j++) {
//                if (i % j == 0) {
//                    murekkeb = true;
//                    break;
//                }
//            }
//            if (murekkeb && i % 3 == 0) { int factorial = 1;
//
//                for (int k = 1; k <= i; k++) {
//                    factorial *= k;
//                }
//
//                System.out.println(i + " ededinin faktoriali: " + factorial);
//
//            }
//        }


//        System.out.println("ededin ustu");
//
//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        int c=1;
//        for (int i=0;i <b;i++) {
//            c *= a;
//        }
//        System.out.println(c);
//
//        System.out.println(Math.pow(a, b));


//        System.out.println("-----Lesson 5-----");

//        int[] arr = {1, 2, 3, 4, 5, 6};
//        int[] arr1 = new int[arr.length];
//        for (int i = arr.length; i > 0; i--) {
//            System.out.println(i + " ");
//
//        }

//        for (int i = 0; i < arr.length; i++) {
//            arr1[i] = arr[arr.length - 1 - i];
//            System.out.println(arr1[i]);
//        }

//        for (int i = arr.length - 1; i >= 0; i--) {
//            System.out.println(arr[i]);
//        }

//        int min = arr[0];
//        int min2;
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] < min) {
//                min = arr[i];
//            }
//        }
//        System.out.println("Massivdeki en kichik eded: " + min);


//        eve !!!!!!!!! System.out.println("Massivdeki en kichik ikinci eded" );

//        int[] arr = {3, 15, 9, 23, 11, 98};
//        int min = arr[0];
//        int min2 = arr[1];
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] < min) {
//                min2 = min;
//                min = arr[i];
//            } else if (arr[i] > min && arr[i] < min2) {
//                min2 = arr[i];
//            }
//        }
//
//        System.out.println("Massivdeki en kichik ikinci eded: " + min2);


//        1. Создайте массив из 8 случайных целых чисел из отрезка [1;10]
//        2. Выведите массив на экран в строку
//        3. Замените каждый элемент с нечётным индексом на ноль
//        4. Снова выведете массив на экран на отдельной строке

//        int[] arr = {1,2,3,5,6,7,8,9};
//
//        for (int i=0;i < arr.length;i++){
//            System.out.print(arr[i]+" ");
//            if (i%2!=0){
//                arr[i]=0;
//            }
//
//        }
//        System.out.println();
//        for(int num:arr) {
//            System.out.print(num+ " ");
//        }


//        System.out.println("-----Lesson 6-----");
//        min eded tap
//                max tapib faktoriali tap
//                tek olculu arrayde her defe min tap elementlerin her birinin uzerinden cixmaq ve

//        System.out.println("--------Yerdeyishme---------");
//        int[] arr1 = {1, 2, 3};
//        int[] arr2 = {4, 5, 6};
//        int[] arr3 = {7, 8, 9};
//
//        int[][] arrM = {arr1, arr2, arr3};
//        for (int i = 0; i < arrM.length; i++) {
//            for (int j = 0; j < arrM[i].length; j++) {
//                System.out.print(arrM[j][i] + " ");
//            }
//            System.out.println();
//        }


//        int[] arr1 = {1, 2, 3, 5};
//        int[] arr2 = {4, 5, 6};
//        int[] arr3 = {7, 8, 9};
//        int[][] arrM = {arr1, arr2, arr3};
//        int maxLen = 0;
//        for (int i = 0; i < arrM.length; i++) {
//            if (arrM[i].length > maxLen) {
//                maxLen = arrM[i].length;
//            }
//        }
//        for (int i = 0; i < maxLen; i++) {
//            for (int j = 0; j < arrM.length; j++) {
//                if (i < arrM[j].length) {
//                    System.out.print(arrM[j][i] + " ");
//                }
//            }
//
//            System.out.println();
//        }


//        System.out.println("------ massivdeki min eded-------");
//
//        int[] arr1 = {1, 2, 3};
//        int[] arr2 = {4, 5, 6};
//        int[] arr3 = {7, 8, 9};
//
//        int[][] arrM = {arr1, arr2, arr3};
//        int min = arrM[0][0];
//
//        for (int i = 0; i < arrM.length; i++) {
//            for (int j = 0; j < arrM[i].length; j++) {
//                if (min > arrM[i][j]) {
//                    min = arrM[i][j];
//                }
//            }
//        }
//        System.out.println(min);


//        System.out.println("------ massivdeki max eded faktoriali-------");

//        int[] arr1 = {7, 2, 3};
//        int[] arr2 = {4, 5, 6};
//        int[] arr3 = {9, 8, 1};
//
//        int[][] arrM = {arr1, arr2, arr3};
//        int max = arrM[0][0];
//        int factorial=1;
//
//        for (int i = 0; i < arrM.length; i++) {
//            for (int j = 0; j < arrM[i].length; j++) {
//                if (max < arrM[i][j]) {
//                    max = arrM[i][j];
//                }
//            }
//        }
//        for (int i = 1; i <= max; i++) {
//            factorial *= i;
//        }
//        System.out.println(factorial);


//        System.out.println("------min eded tap 1 cix-------");
//
//
//        int[] arr = {1, 2, 3, 5, 6, 7};
//        int count = 0;
//        boolean allZero = false;
//
//        while (!allZero) {
//            int min = Integer.MAX_VALUE;
//
//            for (int i = 0; i < arr.length; i++) {
//                System.out.print(arr[i] + " ");
//
//                if (arr[i] < min && arr[i] > 0) {
//                    min = arr[i];
//                }
//            }
//            System.out.println();
//            System.out.println("Min = " + min);
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] > 0) {
//                    arr[i]-=min;
//                }
//            }
//            allZero = true;
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] != 0) {
//                    allZero = false;
//                    break;
//                }
//            }
//            for (int i = 0; i < arr.length; i++) {
//                System.out.print(arr[i]-++ " ");
//            }
//            System.out.println();
//
//            count++;
//        }
//
//        System.out.println("Count = " + count);

//        System.out.println("------ Lesson 7 -------");
//
//        System.out.println("Ferqlini tap");
//
//        int[] arr1 = {1, 2, 3, 4, 5, 6};
//        int[] arr2 = {2, 1, 3, 0, 4, 5, 6};
//        System.out.println("---birinci variant hell----");
//        int sum = 0;
//
//        for (int i=0; i< arr1.length;i++){
//            sum+=arr1[i];
//        }
//        for (int i=0; i< arr2.length;i++){
//            sum-=arr2[i];
//        }
//        System.out.println(sum<0?-sum:sum);


//        int i = 0, j = 0;
//        while (i < arr1.length && j < arr2.length) {
//            if (arr1[i] == arr2[j]) {
//                i++;
//                j++;
//            } else {
//                System.out.println("Ferqli element: " + arr2[i]);
//                break;
//            }
//        }
//        if (j < arr2.length - 1) {
//            System.out.println("Ferqli element: " + arr2[j]);
//        }

//        All.Calculator p = new All.Calculator();
//
//        boolean result = p.isPalindrom(122);

//        System.out.println(result);


//        System.out.println("-------lesson 8----------");
//        All.Customer[] mushteriler = new All.Customer[10];
//
//        int i = 0;
//        while (true) {
//
//            System.out.println("Yeni mushteri elave olunsun?: \n 1.Beli \n 2.Xeyir \n 3.Chixish");
//            System.out.println("cavabi 1 ve ya 2 ve ya 3 kimi daxil et: ");
//            int beli = scanner.nextInt();
//
//            switch (beli) {
//                case 1:
//                    All.Customer customer = new All.Customer();
//                    System.out.println("Mushteri adi daxil et: ");
//                    customer.name = scanner.next();
//                    System.out.println("Mushteri yashi daxil et: ");
//                    customer.age = scanner.nextInt();
//                    mushteriler[i] = customer;
//                    i++;
//                    break;
//                case 2:
//                    for (int j = 0; j < i; j++) {
//                        System.out.println("Mushterilerin siyahisi: " + mushteriler[j].name + " " + mushteriler[j].age);
//                    }
//                    break;
//                case 3:
//                    return;
//                default:
//                    System.out.println("Sehv secim");
//
//            }
//
//
//        }

//        All.MyString myString = new All.MyString();

//        System.out.println("soz daxil et");
//        String soz = scanner.nextLine();

//        System.out.println(myString.reversed("Elnur"));


//        System.out.println(All.MyMath.min(36,23));
//        System.out.println(All.MyMath.max(36,23));
//        System.out.println(All.MyMath.stepen(3,2));
//        System.out.println(All.MyMath.sqrt(36));
//        System.out.println(All.MyMath.factorial(3));


//        -------------Lesson 10------------

//        int[] array = new int[100];
//
//        for (int i = 0; i < array.length; i++) {
//            array[i] = random.nextInt(100) + 1;
//        }
//        int count;
//        for (int i = 0; i < array.length; i++) {
//            count = 1;
//            for (int j = i + 1; j < array.length; j++) {
//                if (array[i] == array[j]) {
//                    count++;
//                }
//            }
//            if (count > 1) {
//                System.out.println("eded " + array[i] + " tekrar olunur: " + count + " defe");
//            }
//        }


//        All.Customer2 customer2 = new All.Customer2("lkdkjnv", "kjn,xmc", 56513);
//        All.RetailCustomer retailCustomer = new All.RetailCustomer("2323", "3321", "nnd","jkdj",5532);
//        All.CooperateCustomer cooperateCustomer = new All.CooperateCustomer("451212", "5654131", "jjlkllm", "lksfjlksdmfl", 4545);
//        customer2.showCustomerInfo();
//        retailCustomer.showRetailCustomerInfo("5465323", "5222512");
//        cooperateCustomer.showCooperateCustomerInfo();


//        Car car = new Car("petrol", 4,
//                "Toyota", "Corolla",
//                2020, 20000, 500);
//
//        Motorcycle moto = new Motorcycle(
//                689, true, "Yamaha", "MT-07",
//                2022, 9000, 200);
//
//        Truck truck = new Truck(
//                60, 50,4, "Volvo", "FH",
//                2019, 50000, 1000);
//
//        System.out.println("---- CAR ----");
//        car.printInfo();
//        System.out.println("Final price: " + car.calculateFinalPrice());
//
//        System.out.println("\n---- MOTORCYCLE ----");
//        moto.printInfo();
//        System.out.println("Final price: " + moto.calculateFinalPrice());
//
//        System.out.println("\n---- TRUCK ----");
//        truck.printInfo();
//        System.out.println("Final price: " + truck.calculateFinalPrice());


//        String result = Mentor.CodeWars.word ("salam dunya");
//        System.out.println(result);
//int square = CodeWars.squareDigits(52);
//        System.out.println(square);

        //Lesson 6

//        Mashin mashin = new Mashin(LocalTime.of(14, 0), LocalTime.of(14, 20), true, 3, 3.2);
//        System.out.println("Mashin gedish haqqi: " + mashin.gedishHaqqi());
//
//        YukMashini yuk = new YukMashini(15, 5, 3.2);
//        System.out.println("YukMashini gedish haqqi: " + yuk.gedishHaqqi());
//
//        Motorbike motor = new Motorbike(120, LocalTime.of(15, 0), LocalTime.of(15, 00), 2, 3.2);
//        System.out.println("Motorbike gedish haqqi: " + motor.gedishHaqqi());


    }
}















