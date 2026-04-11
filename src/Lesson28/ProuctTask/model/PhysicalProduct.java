package Lesson28.ProuctTask.model;






import Lesson28.ProuctTask.Enumlar.City;
import Lesson28.ProuctTask.Enumlar.ProductCategory;
import Lesson28.ProuctTask.Exception.InvalidDiscountException;
import Lesson28.ProuctTask.Range;
import Lesson28.ProuctTask.Service.Discountable;
import Lesson28.ProuctTask.Service.Shippable;

import java.util.Scanner;

public class PhysicalProduct extends Product implements Discountable, Shippable {
    @Range(min=0.1, max=200)
    double weightKg;
    public boolean fragile;

    public PhysicalProduct(long id, String name, double basePrice, ProductCategory category, double weightKg,
                           boolean fragile, String sku, int stock) {
        super(id, name, basePrice, category, sku, stock);
        this.weightKg = weightKg;
        this.fragile = fragile;
    }



    public double finalPrice() {
        if (fragile) {
            return basePrice + 7;
        } else {
            return basePrice;
        }
    }

    public String getType() {
        return "PHYSICAL";
    }

    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 80) {
            throw new InvalidDiscountException("Discount out of range: " + percent);
        }
        return finalPrice() * (1 - percent / 100);
    }
    @Override
    public String toString() {
        return "Product{" +
                "sku='" + sku + '\'' +
                ", name='" + getName() + '\'' +
                ", finalPrice=" + finalPrice() +
                ", category=" + category +
                ", stock=" + stock +
                '}';
    }
    public double shippingCost() {
        if (weightKg <= 1) {
            return 3;
        } else if (weightKg <= 5) {
            return 6;
        } else {
            return 10;
        }
    }

    public double finalPrice(double discountPercent, City city) {

        double productPrice = finalPrice();
        productPrice = productPrice * (1 - discountPercent / 100);

        double deliveryFee;

        System.out.println("Sheher uzre nomre sech: \n 1.BAKU;\n 2.GANJA; \n 3.OTHER ");
        Scanner scanner = new Scanner(System.in);
        int sechim = scanner.nextInt();

        switch (sechim) {
            case 1:
                //Bu hissesi niye lazimdir, eger switch varsa
                city = City.BAKU;
                deliveryFee = 3;
                break;
            case 2:
                city = City.GANJA;
                deliveryFee = 6;
                break;
            case 3:
                city = City.OTHER;
                deliveryFee = 10;
                break;
            default:
                throw new IllegalArgumentException("Yanlis sechim");
        }

//        if (City.BAKU.equals(city)) {
//            deliveryFee = 3;
//        } else if (City.GANJA.equals(city)) {
//            deliveryFee = 6;
//        } else {
//            deliveryFee = 10;
//        }

        if (fragile) {
            deliveryFee += 2;
        }

        return productPrice + deliveryFee;
    }

}
