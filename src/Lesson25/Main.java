package Lesson25;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        MyArrayList<Integer> arrayList = new MyArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);

        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }
        System.out.println(arrayList.size());
        arrayList.remove(2);
        System.out.println(arrayList.size());


        System.out.println("---------- LinkedList-----------------");

        MyLinkedList myLinkedList = new MyLinkedList();
        myLinkedList.add(11);
        myLinkedList.add(12);


        for (int i = 0; i < myLinkedList.size(); i++) {
            System.out.println(myLinkedList.get(i));
        }
        System.out.println(myLinkedList.size());


    }
}















