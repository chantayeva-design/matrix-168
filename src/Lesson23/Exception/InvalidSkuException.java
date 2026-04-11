package Lesson23.Exception;

public class InvalidSkuException extends RuntimeException{
    public InvalidSkuException(String message){
        super(message);
    }
}
