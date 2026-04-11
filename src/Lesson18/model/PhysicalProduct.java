package Lesson18.model;


import Lesson17.Exception.InvalidDiscountException;
import Lesson17.Service.Discountable;
import Lesson17.Service.Shippable;

public class PhysicalProduct extends Product implements Discountable, Shippable {
    double weightKg;
    public boolean fragile;

    PhysicalProduct(long id, String name, double basePrice, String category, double weightKg,
                    boolean fragile, String sku, int stock) {
        super(id, name, basePrice, category, sku, stock);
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

    public String getType(){
        return "PHYSICAL";
    }

    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 80) {
            throw new InvalidDiscountException("Discount out of range: " + percent);
        }
        return finalPrice() * (1 - percent / 100);
    }

    public double shippingCost(){
        if (weightKg <= 1) {
            return 3;
        } else if (weightKg <= 5) {
            return 6;
        } else {
            return 10;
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
