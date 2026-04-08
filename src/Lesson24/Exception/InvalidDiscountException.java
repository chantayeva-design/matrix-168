package Lesson24.Exception;

public class InvalidDiscountException extends RuntimeException{
    public InvalidDiscountException(String message) {
        super(message);
    }
}
