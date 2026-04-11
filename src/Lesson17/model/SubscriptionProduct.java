package Lesson17.model;


import Lesson17.Service.Discountable;
import Lesson17.Exception.InvalidDiscountException;

public class SubscriptionProduct extends Product implements Discountable {
    public int months;
    boolean autoRenew;


    SubscriptionProduct(long id, String name, double basePrice, String category, int months, boolean autoRenew,
                        String sku, int stock) {
        super(id, name, basePrice, category, sku, stock);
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

    public String getType(){
        return "SUBSCRIPTION";
    }
    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 80) {
            throw new InvalidDiscountException("Discount out of range: " + percent);
        }
        return finalPrice() * (1 - percent / 100);
    }


    double finalPrice(int extraMonths) {
        double price = basePrice * (months + extraMonths);
        if (autoRenew) {
            price *= 0.95;
        }
        return price;
    }


    @Override
    double finalPrice() {
        return 0;
    }
}
