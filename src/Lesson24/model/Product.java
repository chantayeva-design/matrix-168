package Lesson24.model;


import Lesson20.Enumlar.ProductCategory;
import Lesson20.Exception.InvalidSkuException;
import Lesson20.Exception.OutOfStockException;
import Lesson23.Annotationlar.NotBlank;
import Lesson23.Annotationlar.Range;
import Lesson23.Annotationlar.SkuFormat;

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
