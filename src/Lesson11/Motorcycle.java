package Lesson11;

public class Motorcycle extends Vehicle {
    int engineVolume;
    boolean hasSidecar;

    public Motorcycle(int engineVolume, boolean hasSidecar,
                      String brand, String model,
                      int year, double basePrice,int discount) {

        super(brand, model, year, basePrice, discount);
        this.engineVolume=engineVolume;
        this.hasSidecar=hasSidecar;
    }

    public void printMotorcycleInfo() {
        super.printInfo();
        System.out.println( "Enginne volume " + engineVolume + "; Side - " + hasSidecar);
    }

    public double calculateFinalPrice(){
        if (hasSidecar){
            return (getBasePrice()+1000);
        }else
            return getBasePrice();
    }


}
