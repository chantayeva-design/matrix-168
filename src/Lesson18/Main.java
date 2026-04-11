package Lesson18;

import Lesson17.Exception.InvalidSkuException;
import Lesson17.model.DigitalProduct;
import Lesson18.Exception.InvoiceFileNotFoundException;
import Lesson18.Exception.InvoiceReadException;
import Lesson18.Service.InvoiceService;

import java.util.Scanner;

public class Main {
    public static void processInvoice(String path) throws InvoiceFileNotFoundException, InvoiceReadException {

        InvoiceService service = new InvoiceService();
        String invoice = service.readInvoice(path);
        System.out.println(invoice);
    }
    public static void main(String[] args) {

        String path = "invoice.txt";

        try {
            processInvoice(path);
        } catch (InvoiceFileNotFoundException e) {
            System.out.println("MAIN: File tapılmadı");
        } catch (InvoiceReadException e) {
            System.out.println("MAIN: File oxuna bilmədi");
        }
    }

}
















