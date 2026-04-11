package Lesson17.model;


import Lesson17.Service.Discountable;
import Lesson17.Exception.InvalidDiscountException;

public class DigitalProduct extends Product implements Discountable {
    double fileSizeMb;
    public String licenseType;           // PERSONAL / BUSINESS
    String platform;

    public DigitalProduct(long id, String name, double basePrice, String category, double fileSizeMb, String licenseType, String platform, String sku, int stock) {
        super(id, name, basePrice, category, sku, stock);
        this.fileSizeMb = fileSizeMb;
        this.licenseType = licenseType;
        this.platform = platform;
    }

    double finalPrice() {
        if ("Business".equals(licenseType)) {
            return basePrice * 1.25;
        } else {
            return basePrice;
        }
    }

    String label() {

        return ("Digital: " + name + "|" + platform + "|" + licenseType);
    }

    public String getType() {
        return "DIGITAL";
    }


    @Override
    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 80) {
            throw new InvalidDiscountException("Discount out of range: " + percent);
        }
        return finalPrice() * (1 - percent / 100);
    }


}


