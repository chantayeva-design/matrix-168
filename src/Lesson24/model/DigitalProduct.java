package Lesson24.model;


import Lesson20.Enumlar.LicenseType;
import Lesson20.Enumlar.Platform;
import Lesson20.Enumlar.ProductCategory;
import Lesson20.Exception.InvalidDiscountException;
import Lesson20.Service.Discountable;
import Lesson23.Annotationlar.Range;

public class DigitalProduct extends Product implements Discountable {
    @Range(min=1, max=500000)
    double fileSizeMb;
    public LicenseType licenseType;           // PERSONAL / BUSINESS
    Platform platform;

    public DigitalProduct(long id, String name, double basePrice, ProductCategory category, double fileSizeMb,
                          LicenseType licenseType, Platform platform, String sku, int stock) {
        super(id, name, basePrice, category, sku, stock);
        this.fileSizeMb = fileSizeMb;
        this.licenseType = licenseType;
        this.platform = platform;
    }

    public double finalPrice() {
        if (licenseType == LicenseType.BUSINESS) {
            return basePrice * 1.25;
        } else {
            return basePrice;
        }
    }

    String label() {

        return (category.name() + getName() + "|" + platform + "|" + licenseType);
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


