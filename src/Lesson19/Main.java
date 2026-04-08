package Lesson19;


import Lesson20.Currency;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(Currency.USD.convert(Currency.EUR, 10));












//        Customer[] customers = new Customer[1];
//        int size = 0;
//
//        while (true) {
//            System.out.println("1. Add customer\n" +
//                    "2. Print all customers\n" +
//                    "3. Update customer (by name + surname)\n" +
//                    "4. Delete customer (by name + surname)\n" +
//                    "0. Exit\n" + "Sechimin nomresini daxil et: ");
//            int k = scanner.nextInt();
//            switch (k) {
//                case 0:
//                    System.exit(0);
//                    break;
//                case 1:
//                    System.out.println("Customer elave et \n Ad daxil et");
//                    String name = scanner.next();
//                    System.out.println("Soyad daxil et:");
//                    String surname = scanner.next();
//                    System.out.println("Yash daxil et:");
//                    int age = scanner.nextInt();
//                    if (size >= customers.length) {
//                        Customer[] newArr = new Customer[customers.length * 2];
//                        for (int i = 0; i < customers.length; i++)
//                            newArr[i] = customers[i];
//                        customers = newArr;
//                    }
//                    customers[size++] = new Customer(name, surname, age);
//                    Customer customer = new Customer(name, surname, age);
//                    customers[size - 1] = customer;
//                    try (FileOutputStream fos = new FileOutputStream("customer.txt");
//                         BufferedOutputStream bos = new BufferedOutputStream(fos);
//                         ObjectOutputStream oos = new ObjectOutputStream(bos);) {
//
//                        oos.writeObject(customers);
//
//
////                        oos.writeObject(customers[size]);
////                        for (int i = 0; i < size; i++) {
////                            oos.writeObject(customers[i]);
////                        }
//                    } catch (FileNotFoundException e) {
//                        throw new RuntimeException(e);
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    break;
//                case 2:
//                    if (size == 0) {
//                        System.out.println("No customers found");
//                    } else {
//                        for (int i = 0; i < size; i++) {
//                            System.out.println(customers[i]);
//                        }
//                    }
//
////                    System.out.println(Arrays.toString(customers));
//                    break;
//                case 3:
//                    System.out.print("Name to update: ");
//                    String name1 = scanner.next();
//                    System.out.print("Surname to update: ");
//                    String surname1 = scanner.next();
//                    System.out.print("New age: ");
//                    int newAge = scanner.nextInt();
//
//                    boolean found = false;
//                    for (int i = 0; i < size; i++) {
//                        if (customers[i].name.equals(name1) &&
//                                customers[i].surname.equals(surname1)) {
//
//                            customers[i].age = newAge;
//                            found = true;
//                            break;
//                        }
//                    }
//
//                    if (found) {
////                        FileHelper.save(customers, size);
//                        System.out.println("Updated");
//                    } else {
//                        System.out.println("Customer not found");
//                    }
//                    break;
//                case 4:
//                    System.out.print("Name to delete: ");
//                    String name2 = scanner.next();
//                    System.out.print("Surname to delete: ");
//                    String surname2 = scanner.next();
//                    boolean found2 = false;
//                    //!!!!не понимаю
//                    for (int i = 0; i < size; i++) {
//                        if (customers[i].name.equals(name2) &&
//                                customers[i].surname.equals(surname2)) {
//
//                            // сдвигаем элементы
//                            for (int j = i; j < size - 1; j++) {
//                                customers[j] = customers[j + 1];
//                            }
//
//                            customers[size - 1] = null;
//                            size--;
//                            found2 = true;
//                            break;
//                        }
//                    }
//
//                    if (found2) {
//                        // сохраняем массив в файл после удаления
//                        try (ObjectOutputStream oos = new ObjectOutputStream(
//                                new BufferedOutputStream(new FileOutputStream("customers.txt")))) {
//                            oos.writeObject(customers);
//
//                            System.out.println("Customer deleted");
//                        } catch (IOException e) {
//                            throw new RuntimeException(e);
//                        }
//                    } else {
//                        System.out.println("Customer not found");
//                    }
//                    break;
//                default:
//                    System.out.println("Bele emeliyyat movcud deyil");
//                    break;
//            } //switch skobkasi
//
//        } //while skobkasi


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

















