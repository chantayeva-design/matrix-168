package Lesson28.ProuctTask.model;




import Lesson28.ProuctTask.Annotationlar.NotBlank;
import Lesson28.ProuctTask.Annotationlar.SkuFormat;
import Lesson28.ProuctTask.Enumlar.ProductCategory;
import Lesson28.ProuctTask.Exception.InvalidSkuException;
import Lesson28.ProuctTask.Exception.OutOfStockException;
import Lesson28.ProuctTask.Range;

import java.security.Key;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class Product {
    long id;
    @NotBlank
    private String name;
    @Range(min=0, max=100000)
    protected double basePrice;
    ProductCategory category;
    @NotBlank @SkuFormat
    public final String sku;
    @Range(min=0, max=1000000)
    int stock;

    public Product(int id, String laptop, int basePrice, Lesson24.Enumlar.ProductCategory productCategory,
                   String sku, int stock, String sku1) {
        this.sku = sku1;
    }


    public Product findBySku(Map<String, Product> map, String sku) {
        return map.get(sku);
    }
    public List<Product> findBySkus(
            Map<String, Product> map,
            List<String> skus) {

        List<Product> result = new ArrayList<>();

        for (String sku : skus) {
            Product product = map.get(sku);
            if (product != null) {
                result.add(product);
            }
        }

        return result;
    }


    @Override
    public String toString() {
        return "Product{" +
                "sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", finalPrice=" + finalPrice() +
                ", category=" + category +
                ", stock=" + stock +
                '}';
    }
    public Product(String sku) {

        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    protected Product(long id, String name, double basePrice, ProductCategory category, String sku, int stock) {
        if (sku == null || sku.isEmpty()) {
            throw new InvalidSkuException("SKU is empty");
        }

        if (!sku.startsWith("PRD-")) {
            throw new InvalidSkuException("SKU format is invalid: " + sku);
        }

        String numberPart = sku.substring(4);

        if (numberPart.isEmpty()) {
            throw new InvalidSkuException("SKU format is invalid: " + sku);
        }

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.category = category;
        this.sku = sku;
        this.stock = stock;
    }

    public final String shortInfo() {

        return (sku + " | " + name + " | " + category);
    }

    public void reserve(int count) {
        if (count <= 0) {
            throw new RuntimeException("Reserve count must be positive");
        } else if (stock < count) {
            throw new OutOfStockException("Not enough stock for " + sku
                    + ". requested=" + count
                    + ", available=" + stock);
        } else {
            stock = stock - count;
            System.out.println("Stok" + stock);
        }
    }

    public abstract String getType();


    public abstract double finalPrice();

    public int getStock() {
        return stock;
    }

    public ProductCategory getCategory() {
        return category;
    }

//    double finalPrice(double discountPercent) {
//        return (basePrice * (1 - discountPercent / 100));
//    }
//
//    double finalPrice(double discountPercent, double deliveryFee) {
//        return (basePrice * (1 - discountPercent / 100) + deliveryFee);
//    }
//
//    String label() {
//        return ("Product: " + name + "| " + category);
//    }
//
//    public String toString() {
//       return ( "Product: " + "category='" + category +", name='" + name + ", id=" + id +", basePrice=" + basePrice+ "\n");
//    }


}
