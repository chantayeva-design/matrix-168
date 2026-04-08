package Lesson24.Exception;

public class InvalidSkuException extends RuntimeException{
    public InvalidSkuException(String message){
        super(message);
    }
}
