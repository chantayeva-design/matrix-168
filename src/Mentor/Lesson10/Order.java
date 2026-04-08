package Mentor.Lesson10;

public class Order {
    Customer customer;
    Book[] books = new Book[5];
    int bookCount;

    public Order(Customer customer, Book[] books){
        this.customer=customer;
        for (Book b : books) {
            if (b == null) continue;

            addBook(b);
        }
    }

    void addBook(Book book) {
        if (bookCount >= books.length) {
            System.out.println("5 kitabdan chox olmasin");
            return;
        }

        books[bookCount] = book;
        bookCount++;
    }


    void getTotalPrice() {
        double totalPrice = 0;
        for (int i = 0; i < bookCount; i++) {
            totalPrice += books[i].getPrice();
        }

        System.out.println(totalPrice);
    }

    void printOrderDetails() {
        customer.printInfo();
        getTotalPrice();
        for (int i = 0; i < bookCount; i++) {
            books[i].printInfo();
        }
    }
}

