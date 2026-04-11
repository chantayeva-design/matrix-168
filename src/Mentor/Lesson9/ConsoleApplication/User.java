package Mentor.Lesson9.ConsoleApplication;

import java.security.InvalidParameterException;

public class User {
    private final int id;
    private String name;
    private String surname;
    private int age;
    private String phoneNumber;

    static int counter = 0;

    public User(String name, String surname, int age, String phoneNumber) {
        this.id = ++counter;
        setName(name);
        setSurname(surname);
        setAge(age);
        setPhoneNumber(phoneNumber);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("boş ola bilməz");
        }
        this.name = name;
    }

    public void setSurname(String surname) {
        if (surname == null) {
            throw new IllegalArgumentException("boş ola bilməz");
        }
        this.surname = surname;
    }

    public void setAge(int age) {
        if (age < 1 || age > 120) {
            throw new IllegalArgumentException();
        }
        this.age = age;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            throw new IllegalArgumentException("boş ola bilməz");
        }
        this.phoneNumber = phoneNumber;
    }
}

