package Lesson18.Exception;

public class OutOfStockException extends RuntimeException{

    public OutOfStockException(String s) {

        super(s);
    }
}
