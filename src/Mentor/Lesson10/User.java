package Mentor.Lesson10;

public class User {
    String name;
     String surName;

    public String getName(){
        return name;
    }
    public String getSurName(){
        return surName;
    }

    User (String name, String surName){
        this.name=name;
        this.surName=surName;
    }

    void printInfo (){
        System.out.println("Istifadechinin adi: " + name + ", Istifadechinin soyadi: " + surName);
    }
}
