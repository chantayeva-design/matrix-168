package service;

import service.Product;

public class Cart {
    int size;
    Product[] items;


    Cart() {
        items = new Product[20];
        size = 0;
    }

    void add(Product p) {
        if (size < items.length) {
            items[size] = p;
            size++;
        } else {
            System.out.println("Cart doludur!");
        }
    }


    double total() {
        double sum = 0;

        for (int i = 0; i < size; i++) {
            sum += items[i].finalPrice();
        }

        return sum;
    }


    void printAll() {

        for (int i = 0; i < size; i++) {
            Product p = items[i];
            System.out.println(p.shortInfo());
            System.out.println(p);
            System.out.println("----------------");
        }
    }


}
