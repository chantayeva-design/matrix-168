package Lesson18.Exception;

public class InvoiceFileNotFoundException extends Exception{
    public InvoiceFileNotFoundException (String message){
        super(message);
    }
}
