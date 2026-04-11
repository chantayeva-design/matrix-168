package Mentor.Other;

import java.time.Duration;
import java.time.LocalTime;

public class Motorbike extends Car {
    double muhherikHecmi;
    LocalTime chatmaVaxti;
    LocalTime yolaDushme;


    Motorbike(double muhherikHecmi,LocalTime chatmaVaxti, LocalTime yolaDushme, double mesafeKm, double defaultOdenish) {
        super(mesafeKm, defaultOdenish);
        this.muhherikHecmi=muhherikHecmi;
        this.chatmaVaxti=chatmaVaxti;
        this.yolaDushme=yolaDushme;
    }
    double gedishHaqqi(LocalTime chatmaVaxti, LocalTime yolaDushme, double muhherikHecmi) {
        long minutes = Duration.between(chatmaVaxti, yolaDushme).toMinutes();
        if (minutes > 3 && muhherikHecmi>100) {
            return super.gedishHaqqi() * ((minutes - 3)*0.1) + (super.gedishHaqqi() * ((minutes - 3) * 0.1)) * 0.1;
        } else if (minutes > 3) {
            return super.gedishHaqqi() * ((minutes - 3) * 0.1);
        }else if (minutes < 3 &&muhherikHecmi>100){
            return super.gedishHaqqi() + super.gedishHaqqi()*0.1;
        }else {
            return super.gedishHaqqi();
        }
    }


}
