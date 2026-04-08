package Lesson12;

public class Triangle extends Shape{
    double h;

    public Triangle (double h, double length) {
        super (length);
        this.h=h;
    }

    public double area(){
        return 0.5*(length*h);
    }

    public double perimetr(){
        return 3*length;
    }

}
