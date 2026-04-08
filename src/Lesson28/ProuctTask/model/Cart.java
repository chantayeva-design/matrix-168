package Lesson28.ProuctTask.model;


public class Cart {
    public int size;
    public Product[] items;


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
        if (p==null){
            throw new RuntimeException("Product is null");
        }
        if (p!=null){
            throw new RuntimeException("Cart is full");
        }
    }


    public double total() {
        double sum = 0;

        for (int i = 0; i < size; i++) {
            sum += items[i].finalPrice();
        }

        return sum;
    }
//
//
//    void printAll() {
//
//        for (int i = 0; i < size; i++) {
//            Product p = items[i];
//            System.out.println(p.shortInfo());
//            System.out.println(p);
//            System.out.println("----------------");
//        }
//    }


}
