package Lesson28.ProuctTask.Service;


import Lesson20.Exception.InvoiceFileNotFoundException;
import Lesson20.Exception.InvoiceReadException;

import java.io.FileReader;
import java.io.IOException;

public class InvoiceService {
    public String readInvoice(String filePath) throws InvoiceFileNotFoundException, InvoiceReadException {
        if (filePath == null) {
            throw new InvoiceFileNotFoundException("Fayl tapilmadi");
        }
        try (FileReader fr = new FileReader(filePath)) {
            fr.read();
        } catch (IOException e) {
            throw new InvoiceReadException("Exeption");
        } return filePath;
    }
}
