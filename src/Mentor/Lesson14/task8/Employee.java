package Mentor.Lesson14.task8;

import org.apache.poi.ss.formula.functions.T;

public class Employee implements Comparable<Employee> {
    int id;
    String name;
    String departament;
    double salary;

    public Employee(int id, String name, String departament, double salary) {
        this.id = id;
        this.name = name;
        this.departament = departament;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary + " " + departament;
    }

    public int compare(Employee e1, Employee e2) {
        return e1.departament.compareTo(e2.departament);
    }
}
