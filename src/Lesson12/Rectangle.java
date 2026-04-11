package Lesson12;

public class Rectangle extends Shape{

    public Rectangle(double length){
        super (length);
    }
    public double area(){
        return length*length;
    }

    public double perimetr(){
        return 4*length;
    }
}
