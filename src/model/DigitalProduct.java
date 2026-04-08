package model;

import Lesson12.Product;
import Lesson15.Discountable;

public class DigitalProduct extends Product  {
    double fileSizeMb;
    String licenseType;           // PERSONAL / BUSINESS
    String platform;

    DigitalProduct(long id, String name, double basePrice, String category, double fileSizeMb, String licenseType, String platform, String sku) {
        super(id, name, basePrice, category, sku);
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



}
