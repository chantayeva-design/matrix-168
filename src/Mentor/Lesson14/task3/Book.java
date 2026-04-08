package Mentor.Lesson14.task3;

public class Book {
    private int id;
    private String title;
    private double price;

    public int getId() {
        return id;
    }
    public String getTitle(){
        return title;
    }

    public double getPrice() {
        return price;
    }
    Book(int id, String title, double price){
        this.id = id;
        this.title = title;
        this.price = price;
    }

    @Override
    public String toString() {
        return "{name='" + title + "', age=" + price + "}";
    }


}
