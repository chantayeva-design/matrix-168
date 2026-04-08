package Lesson28.ProuctTask.model;


//import Lesson20.Enumlar.ProductCategory;
//import Lesson20.Exception.InvalidDiscountException;
//import Lesson20.Service.Discountable;
//import Lesson23.Annotationlar.Range;

import Lesson28.ProuctTask.Enumlar.ProductCategory;
import Lesson28.ProuctTask.Exception.InvalidDiscountException;
import Lesson28.ProuctTask.Range;
import Lesson28.ProuctTask.Service.Discountable;

public class SubscriptionProduct extends Product implements Discountable {
    @Range(min=1, max=36)
    public int months;
    boolean autoRenew;



   public SubscriptionProduct(long id, String name, double basePrice, ProductCategory category, int months, boolean autoRenew,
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

    @Override
    public double finalPrice() {
        return 0;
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


}
