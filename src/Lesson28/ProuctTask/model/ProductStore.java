package Lesson28.ProuctTask.model;


import Lesson28.ProuctTask.Enumlar.LicenseType;
import Lesson28.ProuctTask.Enumlar.Platform;
import Lesson28.ProuctTask.Enumlar.ProductCategory;

import java.util.ArrayList;
import java.util.List;

public class ProductStore {
    List<Product> products = new ArrayList<>();


    public static List<Product> seed() {
        List<Product> products = new ArrayList<>();
// PhysicalProduct (5 ədəd)
        products.add(new PhysicalProduct(1, "Laptop", 1200,
                ProductCategory.ELECTRONICS, 1.5,
                true, "PRD-1423", 10));
        products.add(new PhysicalProduct(2, "Glass Vase", 50,
                ProductCategory.ELECTRONICS,
                2.5, true, "PRD-2356", 15));
        products.add(new PhysicalProduct(3, "Phone", 800,
                ProductCategory.ELECTRONICS,
                1.2, true, "PRD-2356", 13));
        products.add(new PhysicalProduct(4, "TV", 900, ProductCategory.ELECTRONICS,
                1.2, true, "PRD-2356", 12));
        products.add(new PhysicalProduct(5, "Mirror", 100, ProductCategory.ELECTRONICS,
                1.2, true, "PRD-2356", 13));

        // DigitalProduct (5 ədəd)
        products.add(new DigitalProduct(6, "Photoshop", 200,
                ProductCategory.SERVICE, 123, LicenseType.PERSONAL, Platform.WINDOWS, "PRD-6978", 16));
        products.add(new DigitalProduct(7, "Antivirus", 100,
                ProductCategory.SERVICE, 123, LicenseType.PERSONAL, Platform.WINDOWS, "PRD-6278", 10));
        products.add(new DigitalProduct(8, "Office", 150,
                ProductCategory.SERVICE, 123, LicenseType.PERSONAL, Platform.WINDOWS, "PRD-6378", 12));
        products.add(new DigitalProduct(9, "IDE License", 300,
                ProductCategory.SERVICE, 123, LicenseType.PERSONAL, Platform.WINDOWS, "PRD-6178", 13));
        products.add(new DigitalProduct(10, "VPN", 80,
                ProductCategory.SERVICE, 123, LicenseType.PERSONAL, Platform.WINDOWS, "PRD-6478", 16));

        // SubscriptionProduct (3 ədəd)
        products.add(new SubscriptionProduct(11, "Netflix", 15,
                ProductCategory.SERVICE, 3, true, "PRD-7169", 13));
        products.add(new SubscriptionProduct(12, "Spotify", 10,
                ProductCategory.SERVICE, 3, true, "PRD-7369", 23));
        products.add(new SubscriptionProduct(13, "Cloud Storage", 20,
                ProductCategory.SERVICE, 3, true, "PRD-7469", 15));

        // GiftCard (2 ədəd)
        products.add(new GiftCard(14, "Gift Card 50", 50,
                ProductCategory.SERVICE, "PRD-4456", 135, 50));
        products.add(new GiftCard(15, "Gift Card 100", 100,
                ProductCategory.SERVICE, "PRD-4256", 130, 50));

        for (Product p : products) {
            System.out.println(p);
        }
        return products;
    }
}


