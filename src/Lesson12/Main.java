package Lesson12;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        Product[] products = {
//
//                // DigitalProduct (2 ədəd)
//                new DigitalProduct(1, "Antivirus", 50.0, "Software",
//                        300, "PERSONAL", "Windows"),
//
//                new DigitalProduct(2, "Design Tool", 120.0, "Software",
//                        500, "BUSINESS", "Mac"),
//
//                //  PhysicalProduct (2 ədəd)
//                new PhysicalProduct(3, "Glass Cup", 10.0, "Kitchen",
//                        0.4, true),
//
//                new PhysicalProduct(4, "Chair", 80.0, "Furniture",
//                        7.5, false),
//
//                //  SubscriptionProduct (1 ədəd)
//                new SubscriptionProduct(5, "Netflix", 10.0, "Service",
//                        6, true)
//        };
//
//        System.out.println(Arrays.toString(products));
//
//
//        //Bu hissenin basha dushmedim
//
//        DigitalProduct dp = (DigitalProduct) products[1];
//        System.out.println("Design Tool with 20% discount: " + dp.finalPrice(20));
//
//        // PhysicalProduct: finalPrice(double discountPercent, String city)
//        PhysicalProduct pp = (PhysicalProduct) products[2];
//        System.out.println("Glass Cup with 10% discount to Baku: " + pp.finalPrice(10, "Baku"));
//
//        // SubscriptionProduct: finalPrice(int extraMonths)
//        SubscriptionProduct sp = (SubscriptionProduct) products[4];
//        System.out.println("Netflix + 2 extra months: " + sp.finalPrice(2));

        GiftCard giftCard = new GiftCard(1, "Gift Card", 200, "Gift", "GC-100", 200);

        DigitalProduct digitalBusiness = new DigitalProduct(2, "Photoshop", 100, "Software", 500,
                "DP-101", "BUSINESS", "khk");

        DigitalProduct digitalPersonal = new DigitalProduct(3, "Antivirus", 50,
                "Software", 200, "DP-102", "PERSONAL", "kbk");

        PhysicalProduct physicalFragile = new PhysicalProduct(4, "Glass", 80, "Home", 2.5, true,"khk");

        PhysicalProduct physicalNormal = new PhysicalProduct(5, "Chair", 120, "Furniture", 10, false, "hkhkjh");

        SubscriptionProduct subscription = new SubscriptionProduct(6, "Netflix", 10, "Streaming", 12, true, "khdk");


        Cart cart = new Cart();

        cart.add(giftCard);
        cart.add(digitalBusiness);
        cart.add(digitalPersonal);
        cart.add(physicalFragile);
        cart.add(physicalNormal);
        cart.add(subscription);


        cart.printAll();


        CheckoutService service = new CheckoutService();
        service.processCart(cart);


        Product p = new PhysicalProduct(7, "Table", 150, "Furniture", 15, false, "gkgk");   // UPCAST

        if (p instanceof PhysicalProduct) {
            PhysicalProduct pp = (PhysicalProduct) p; // DOWNCAST
            System.out.println("Downcast successful for " + pp.sku);
        }
    }

}
















