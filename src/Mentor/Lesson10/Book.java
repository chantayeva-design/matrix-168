package Mentor.Lesson10;

public class Book {
    String name;
    String author;
    private double price;

    public double getPrice() {
        return price;
    }

    public double setPrice() {
        if (price < 0) {
            System.out.println("Qiymət 0 və ya daha çox olmalıdır");
        }
        return price;
    }

    Book(String name, String author, double price){
        this.name=name;
        this.author=author;
        this.price=price;
    }
    void printInfo(){
        System.out.println("Kitabin adi: "+ this.name+ ", kitabin muellifi: " + this.author + ", Qiymet: "+setPrice());
    }
}
