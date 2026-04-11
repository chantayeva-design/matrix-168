package Mentor.Other;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Mentor {
    public static void main(String[] args) {

        Scanner scaner = new Scanner(System.in);


//        int n = 2000;
//        int qaliq = n;
//        int xerclenmish = 0;
//        double komissiya = 0;
//
//        while (qaliq > 0) {
//            System.out.println("Xerci daxil et:");
//            int xerc = scaner.nextInt();
////            qaliq -= xerc;
//            xerclenmish += xerc;
//
//            if (xerclenmish > 1500) {
//                komissiya = (double) xerc * 0.02;
//                System.out.println("Komissiya mebleghi:" + komissiya);
//            }
//            xerclenmish+=komissiya;
//            qaliq -= (xerc + komissiya);
//            if (qaliq >= 0) {
//                System.out.println("Kartda qaliq:" + qaliq);
//            } else
//                break;
//            System.out.println("Xerclenmish " + xerclenmish);
//
//        }


//lesson 5
//        List<String> list = new ArrayList<>();
//
//        list.add("Sadiq");
//        list.add("Deniz");
//        list.add("Leyla");
//        list.add("Elshen");
//        list.add("Aytekin");
//        list.add("Sofiya");
//        list.add("Toghrul");
//        list.add("Sabir");
//
//        while (true) {
//            System.out.println("Ad daxil et:");
//            String ad = scaner.next();
//
//            if (list.contains(ad)) {
//                list.remove(ad);
//                System.out.println(ad + " silindi");
//                System.out.println(list);
//            } else if (ad.equalsIgnoreCase("stop")) {
//                break;
//            } else {
//                list.add(ad);
//                System.out.println(ad + " elave olundu");
//                System.out.println(list);
//            }
//
//        }

//lesson 6
        //   ------------Task1----------

//        String[] arr = {"A", "B", "C", "D"};
//
//        List<String> list = new ArrayList<>();
//
//        for (int i = arr.length-1; i >=0; i--) {
//            list.add(arr[i]);
//        }
////        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
////        Collections.reverse(list); bunu GPT təklif etdi
//        System.out.println(list);


        //---------Task 2-----------

//        List<Integer> list = new ArrayList<>(Arrays.asList(5, 12, 7, 20, 3, 18));
//        List<Integer> newList = new ArrayList<>();
//
//        for (int i = 0; i < list.size(); i++) {
//            if (list.get(i) > 10) {
//                newList.add(list.get(i));
//            }
//        }
//        System.out.println(newList);

        //---------Task 3-----------
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(3, 4, 5));
        List<Integer> newList = new ArrayList<>();
        for (int i = 0; i < list1.size(); i++) {
            newList.add(list1.get(i));
        }

        for (int i = 0; i < list2.size(); i++) {
            if (!newList.contains(list2.get(i))) {
                newList.add(list2.get(i));
            }
        }
        System.out.println(newList);


    }

}

