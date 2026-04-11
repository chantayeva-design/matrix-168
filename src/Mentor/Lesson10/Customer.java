package Mentor.Lesson10;

public class Customer extends User{

    Customer(String name, String surName) {
        super(name, surName);
    }

    @Override
    void printInfo() {
        System.out.println("Istifadechinin adi: " + name + ", Istifadechinin soyadi: " + this.surName);
    }
}
