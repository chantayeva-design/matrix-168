package Lesson24.Exception;

public class OutOfStockException extends RuntimeException{

    public OutOfStockException(String s) {

        super(s);
    }
}
