package Lesson11;

public class Vehicle {
    String brand;
    String model;
    int year;
    double basePrice;
    int discount;

    public Vehicle(String brand, String model, int year, double basePrice, int discount) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.basePrice = basePrice;
        this.discount = discount;
    }

     public void printInfo(){
        System.out.println( "Brand: " + brand +
                ", Model: " + model +
                ", Year: " + year +
                ", Base price: " + basePrice);
    }

     double calculateFinalPrice(){
        return basePrice-discount;
    }


}
