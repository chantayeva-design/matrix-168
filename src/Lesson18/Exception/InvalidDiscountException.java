package Lesson18.Exception;

public class InvalidDiscountException extends RuntimeException{
    public InvalidDiscountException(String message) {
        super(message);
    }
}
