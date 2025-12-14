package Lesson11;

public class Car extends Vehicle {
    String engineType;
    int doors;


    public Car(String engineType, int doors, String brand, String model, int year, double basePrice, int discount) {
        super(brand, model, year, basePrice, discount);
        this.engineType = engineType;
        this.doors = doors;
    }

    void printCarInfo() {
        super.printInfo();
        System.out.println( "Enginne Type " + engineType + "; Doors - " + doors);
    }

    public double calculateFinalPrice(){
       return (getBasePrice()+doors*500);
    }
}
