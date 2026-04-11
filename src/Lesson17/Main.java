package Lesson17;

import Lesson17.Exception.InvalidSkuException;
import Lesson17.model.DigitalProduct;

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

//        GiftCard giftCard = new GiftCard(1, "Gift Card", 200,
//                "Gift", "GC-100", 200, 10);
        try {
            DigitalProduct digitalBusiness = new DigitalProduct(2, "Photoshop", 100,
                    "Software", 500, "DP-101", "BUSINESS", null, 10);
        } catch (InvalidSkuException digitalBusiness) {
            System.out.println("Exception " + digitalBusiness.getMessage());
        }


//        DigitalProduct digitalPersonal = new DigitalProduct(3, "Antivirus", 50,
//                "Software", 200, "DP-102", "PERSONAL", "kbk", 10);
//
//        PhysicalProduct physicalFragile = new PhysicalProduct(4, "Glass", 80, "Home",
//                2.5, true, "khk", 10);
////sku bosh olan
//
//        PhysicalProduct physicalNormal = new PhysicalProduct(5, "Chair", 120, "Furniture",
//                10, false, "", 10);
//
//        SubscriptionProduct subscription = new SubscriptionProduct(6, "Netflix", 10,
//                "Streaming", 12, true, "khdk", 10);

//        giftCard.getType();
//        digitalBusiness.getType();
//        digitalPersonal.getType();
//        physicalFragile.getType();
//        physicalNormal.getType();
//        subscription.getType();


//        CheckoutService checkoutService = new CheckoutService();
//        checkoutService.printExtraInfo(physicalFragile);


        //Basha dushmedim Main-də aşağıdakı ssenariləri mütləq test et:
        //
        //A) Invalid SKU testi:
        //- sku-nu boş ver və gör exception atılır (try-catch ilə tut və mesaj çap et)
        //
        //B) Invalid discount testi:
        //- applyDiscount(90) çağır (80-dən böyük) -> InvalidDiscountException atılmalıdır
        //
        //C) Out of stock testi:
        //- stock=0 olan PhysicalProduct yarat
        //- checkout zamanı p.reserve(1) -> OutOfStockException atılmalıdır
        //
        //D) Normal flow:
        //- stock-u yetərli olan product-larla checkout uğurla işləsin
        //
        //QEYD:
        //- Hər ssenarini try-catch ilə idarə et və proqramın dayanmadığını göstər.
    }

}
















