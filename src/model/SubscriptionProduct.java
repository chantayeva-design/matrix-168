package model;

import model.Product;

public class SubscriptionProduct extends Product {
    int months;
    boolean autoRenew;


    SubscriptionProduct(long id, String name, double basePrice, String category, int months, boolean autoRenew, String sku) {
        super(id, name, basePrice, category, sku);
        this.months = months;
        this.autoRenew = autoRenew;
    }

    double finalPrice(double basePrice, int months) {
        double price = basePrice * months;
        if (autoRenew) {
            price *= 0.95;
        }
        return price;
    }


    double finalPrice(int extraMonths) {
        double price = basePrice * (months + extraMonths);
        if (autoRenew) {
            price *= 0.95;
        }
        return price;
    }


}
