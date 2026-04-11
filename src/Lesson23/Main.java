package Lesson23;


import Lesson23.Enumlar.LicenseType;
import Lesson23.Enumlar.Platform;
import Lesson23.Enumlar.ProductCategory;
import Lesson23.Service.ReflectionReport;
import Lesson23.Service.Validator;
import Lesson23.model.DigitalProduct;
import Lesson23.model.Product;
import Lesson23.model.SubscriptionProduct;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.Month;
import java.util.Random;
import java.util.Scanner;

import static Lesson23.Enumlar.LicenseType.*;
import static Lesson23.Enumlar.Platform.*;
import static Lesson23.Enumlar.ProductCategory.*;

public class Main {
//public static void validationCustomer(Customer customer) throws NoSuchFieldException, IllegalAccessException,ValidationException{
//    Field field =customer.getClass().getDeclaredField("age");
//    field.setAccessible(true);
//    Integer age=(Integer) field.get(customer);

    /// /Min min=
//}
    public static void main(String[] args) {
        DigitalProduct validProduct = new DigitalProduct(
                1, "Valid Digital", 100, Lesson20.Enumlar.ProductCategory.ELECTRONICS,
                500, Lesson20.Enumlar.LicenseType.PERSONAL, Lesson20.Enumlar.Platform.MAC, "PRD-1001", 10
        );

        try {
            Validator.validate(validProduct);
            System.out.println("VALIDATION PASSED: " + validProduct.shortInfo());
        } catch (ValidationException | Lesson23.Exception.ValidationException e) {
            System.out.println("VALIDATION ERROR: " + e.getMessage());
        }

        // -----------------------------
        // B) Səhv SKU
        // -----------------------------
        DigitalProduct wrongSku = new DigitalProduct(
                2, "Wrong SKU", 50, Lesson20.Enumlar.ProductCategory.SERVICE,
                200, Lesson20.Enumlar.LicenseType.PERSONAL, Lesson20.Enumlar.Platform.WINDOWS, "ABC-1", 5
        );

        try {
            Validator.validate(wrongSku);
        } catch (ValidationException e) {
            System.out.println("VALIDATION ERROR (SKU): " + e.getMessage());
        } catch (Lesson23.Exception.ValidationException e) {
            throw new RuntimeException(e);
        }

        // -----------------------------
        // C) BasePrice mənfi
        // -----------------------------
        DigitalProduct negativePrice = new DigitalProduct(
                3, "Negative Price", -5, Lesson20.Enumlar.ProductCategory.ELECTRONICS,
                100, Lesson20.Enumlar.LicenseType.PERSONAL, Lesson20.Enumlar.Platform.LINUX, "PRD-1002", 5
        );

        try {
            Validator.validate(negativePrice);
        } catch (ValidationException | Lesson23.Exception.ValidationException e) {
            System.out.println("VALIDATION ERROR (basePrice): " + e.getMessage());
        }

        // -----------------------------
        // D) Subscription months 0
        // -----------------------------
        SubscriptionProduct invalidSubscription = new SubscriptionProduct(
                4, "Invalid Subscription", 50, Lesson20.Enumlar.ProductCategory.SERVICE,
                0, true, "PRD-1003", 10);

        try {
            Validator.validate(invalidSubscription);
        } catch (ValidationException | Lesson23.Exception.ValidationException e) {
            System.out.println("VALIDATION ERROR (months): " + e.getMessage());
        }


        System.out.println("\n--- Product Reflection Report ---");
        ReflectionReport.printReport(Product.class);

        System.out.println("\n--- DigitalProduct Reflection Report ---");
        ReflectionReport.printReport(DigitalProduct.class);
    }


}















