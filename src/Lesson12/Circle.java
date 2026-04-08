package Lesson12;

public class Circle extends Shape{
    double r;

    public Circle(double r, double length){
        super (length);
        this.r=r;
    }
    public double area(){
        return 3.14*(r*r);
    }

    public double perimetr(){
        return length;
    }


}

