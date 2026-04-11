package Lesson15;


import Lesson12.Cart;

public class CheckoutService {
    void applySpecialRules(Lesson15.Product p) {

        // 1) PhysicalProduct
        if (p instanceof Lesson15.PhysicalProduct) {
            Lesson15.PhysicalProduct pp = (PhysicalProduct) p; // downcast

            if (pp.fragile) {
                System.out.println(
                        "FRAGILE handling applied for " + pp.sku
                );
            }
        }
        // 2) DigitalProduct
        else if (p instanceof Lesson15.DigitalProduct) {
            Lesson15.DigitalProduct dp = (DigitalProduct) p; // downcast

            if (dp.licenseType.equals("BUSINESS")) {
                System.out.println(
                        "BUSINESS license verified for " + dp.sku
                );
            }
        }

        // 3) SubscriptionProduct
        else if (p instanceof Lesson15.SubscriptionProduct) {
            Lesson15.SubscriptionProduct sp = (SubscriptionProduct) p; // downcast

            if (sp.months >= 12) {
                System.out.println(
                        "LONG subscription: " + sp.months + " months for " + sp.sku
                );
            }
        }

        // 4) GiftCard
        else if (p instanceof GiftCard) {
            GiftCard gc = (GiftCard) p; // downcast

            System.out.println(
                    "GiftCard ready to redeem: " + gc.amount + " for " + gc.sku
            );
        }
    }

    void printExtraInfo(Lesson15.Product p) {

        if (p instanceof Discountable) {
            Discountable d = (Discountable) p;
            double discountedPrice = d.applyDiscount(10);
            System.out.println("10% endirimli qiymet: " + discountedPrice);

        } else if (p instanceof Shippable) {
            Shippable sh = (Shippable) p;
            double discountedPrice = sh.shippingCost();
            System.out.println(sh.shippingCost());
        }
    }

//    void processCart(Cart cart) {
//
//        for (int i = 0; i < cart.size; i++) {
//            Product p = cart.items[i];
//            applySpecialRules(p);
//        }
//
//        System.out.println("TOTAL: " + cart.total());
//    }
}

