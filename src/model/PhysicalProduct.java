package model;

import model.Product;

public class PhysicalProduct extends Product {
    double weightKg;
    boolean fragile;

    PhysicalProduct(long id, String name, double basePrice, String category, double weightKg, boolean fragile, String sku) {
        super(id, name, basePrice, category, sku);
        this.weightKg = weightKg;
        this.fragile = fragile;
    }

    double finalPrice() {
        if (fragile) {
            return basePrice + 7;
        } else {
            return basePrice;
        }
    }

    double finalPrice(double discountPercent, String city) {

        double productPrice = finalPrice();
        productPrice = productPrice * (1 - discountPercent / 100);

        double deliveryFee;

        if ("Baku".equals(city)) {
            deliveryFee = 3;
        } else if ("Ganja".equals(city)) {
            deliveryFee = 6;
        } else {
            deliveryFee = 10;
        }

        if (fragile) {
            deliveryFee += 2;
        }

        return productPrice + deliveryFee;
    }

}
