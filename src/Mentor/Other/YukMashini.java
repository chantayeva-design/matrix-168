package Mentor.Other;

public class YukMashini extends Car {
    double yuk;

    YukMashini(double yuk, double mesafeKm, double defaultOdenish) {
        super(mesafeKm, defaultOdenish);
        this.yuk = yuk;
    }

    double gedishHaqqi(double yuk) {

        if (yuk > 10) {
            return super.gedishHaqqi() + (super.gedishHaqqi() * 0.15);
        } else {
            return super.gedishHaqqi();
        }
    }
}
