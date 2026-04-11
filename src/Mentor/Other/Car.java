package Mentor.Other;

public class Car {
    double mesafeKm;
    double defaultOdenish = 3.2;

    Car(double mesafeKm, double defaultOdenish){
        this.mesafeKm=mesafeKm;
        this.defaultOdenish=defaultOdenish;
    }

    double gedishHaqqi(){
        if (mesafeKm<=1){
            return defaultOdenish;
        }else {
            return defaultOdenish+mesafeKm*2;
        }
    }

}
