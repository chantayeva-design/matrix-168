package Lesson18.Exception;

public class InvalidSkuException extends RuntimeException{
    public InvalidSkuException(String message){
        super(message);
    }
}
