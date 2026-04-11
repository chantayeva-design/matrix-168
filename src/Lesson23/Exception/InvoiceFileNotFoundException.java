package Lesson23.Exception;

public class InvoiceFileNotFoundException extends Exception{
    public InvoiceFileNotFoundException (String message){
        super(message);
    }
}
