package service;

import Lesson12.Cart;
import Lesson12.DigitalProduct;
import Lesson12.GiftCard;
import Lesson12.PhysicalProduct;
import Lesson12.Product;
import Lesson12.SubscriptionProduct;
import service.*;

public class CheckoutService {
    void applySpecialRules(Lesson12.Product p) {

        // 1) PhysicalProduct
        if (p instanceof PhysicalProduct) {
            PhysicalProduct pp = (PhysicalProduct) p; // downcast

            if (pp.fragile) {
                System.out.println(
                        "FRAGILE handling applied for " + pp.sku
                );
            }
        }

        // 2) DigitalProduct
        else if (p instanceof DigitalProduct) {
            DigitalProduct dp = (DigitalProduct) p; // downcast

            if (dp.licenseType.equals("BUSINESS")) {
                System.out.println(
                        "BUSINESS license verified for " + dp.sku
                );
            }
        }

        // 3) SubscriptionProduct
        else if (p instanceof SubscriptionProduct) {
            SubscriptionProduct sp = (SubscriptionProduct) p; // downcast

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

    void processCart(Cart cart) {

        for (int i = 0; i < cart.size; i++) {
            Product p = cart.items[i];
            applySpecialRules(p);
        }

        System.out.println("TOTAL: " + cart.total());
    }
}

