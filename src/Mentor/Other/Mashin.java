package Mentor.Other;

import java.time.Duration;
import java.time.LocalTime;

public class Mashin extends Car {
    LocalTime chatmaVaxti;
    LocalTime yolaDushme;
    boolean elektrikMuherrik;

    Mashin(LocalTime chatmaVaxti, LocalTime yolaDushme, boolean elektrikMuherrik, double mesafeKm, double defaultOdenish) {
        super(mesafeKm, defaultOdenish);
        this.chatmaVaxti = chatmaVaxti;
        this.yolaDushme = yolaDushme;
        this.elektrikMuherrik = elektrikMuherrik;
    }

    double gedishHaqqi(LocalTime chatmaVaxti, LocalTime yolaDushme, boolean elektrikMuherrik) {
        long minutes = Duration.between(chatmaVaxti, yolaDushme).toMinutes();
        if (minutes > 3 && elektrikMuherrik) {
            return super.gedishHaqqi() * ((minutes - 3)*0.5) - (super.gedishHaqqi() * ((minutes - 3) * 0.5)) * 0.15;
        } else if (minutes > 3) {
            return super.gedishHaqqi() * ((minutes - 3) * 0.5);
        }else if (minutes < 3 &&elektrikMuherrik){
            return super.gedishHaqqi() - super.gedishHaqqi()*0.15;
        }else {
            return super.gedishHaqqi();
        }
    }
}
