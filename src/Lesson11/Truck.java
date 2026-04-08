package Lesson11;

public class Truck extends Vehicle {
    double loadCapacity;
    double maxCapacity;
    int axles;



    public Truck(double loadCapacity, double maxCapacity, int axles,
                 String brand, String model, int year,
                 double basePrice, int discount) {

        super(brand, model, year, basePrice, discount);

        //Bu hissəni başa düşmədim!!
        if (loadCapacity > maxCapacity) {
            System.out.println("Xəta: loadCapacity maxCapacity-dan böyükdür!");
            return;
        }

        this.loadCapacity=loadCapacity;
        this.maxCapacity=maxCapacity;
        this.axles=axles;
    }


    public void printTruckInfo() {
        super.printInfo();
        System.out.println("Capacity " + loadCapacity + "; Axles - " + axles);
    }

    public double calculateFinalPrice(){
        return (basePrice + loadCapacity * 1500 + axles * 800);
    }


}
