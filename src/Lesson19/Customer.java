package Lesson19;

import java.io.Serializable;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    String surname;
    int age;
    Customer(String name,String surname, int age){
        this.name=name;
        this.surname=surname;
        this.age=age;
    }
    public String toString (){
        return "ad: " + name + " soyad: " + surname + " yash: " + age ;
    }
}
