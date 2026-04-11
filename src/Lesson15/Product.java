package Lesson15;

public abstract class Product {
    long id;
    public String name;
    protected double basePrice;
    String category;
    public final String sku;


    protected Product(long id, String name, double basePrice, String category, String sku) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.category = category;
        this.sku = sku;
    }

    public final String shortInfo() {
        return (sku + " | " + name + " | " + category);
    }

    public abstract String getType();


    abstract double finalPrice();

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
