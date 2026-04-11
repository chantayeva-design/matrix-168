package Mentor.Lesson14.task23;

public class Laptop {
    String brand;
    int ram;
    double price;

    public Laptop(String brand, int ram, double price) {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }

    @Override
    public String toString() {
        return brand + " - RAM: " + ram + "GB - Price: " + price;
    }
}
