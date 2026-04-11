package Lesson28.ProuctTask.Service;


import Lesson20.Exception.InvalidDiscountException;
import Lesson20.Exception.InvoiceFileNotFoundException;
import Lesson20.Exception.InvoiceReadException;
import Lesson20.Exception.OutOfStockException;
import Lesson20.model.*;
import Lesson23.Exception.ValidationException;

public class CheckoutService {
    InvoiceService invoiceService = new InvoiceService();
    public void printInvoice(String filePath) {
        try {

            String invoice = invoiceService.readInvoice(filePath);
            System.out.println("----- INVOICE -----");
            System.out.println(invoice);
        } catch (InvoiceFileNotFoundException e) {
            System.out.println("Invoice file tapılmadı: " + e.getMessage());
        } catch (InvoiceReadException e) {
            System.out.println("Invoice oxunarkən xəta baş verdi: " + e.getMessage());
        }
    }
    void applySpecialRules(Product p) {

        // 1) PhysicalProduct
        if (p instanceof PhysicalProduct) {
            PhysicalProduct pp = (PhysicalProduct) p; // downcast

            if (pp.fragile) {
                System.out.println(
                        "FRAGILE handling applied for " + pp.sku
                );
            }
        }
        // 2) DigitalProduct
        else if (p instanceof DigitalProduct) {
            DigitalProduct dp = (DigitalProduct) p; // downcast

            if (dp.licenseType.equals("BUSINESS")) {
                System.out.println(
                        "BUSINESS license verified for " + dp.sku
                );
            }
        }

        // 3) SubscriptionProduct
        else if (p instanceof SubscriptionProduct) {
            SubscriptionProduct sp = (SubscriptionProduct) p; // downcast

            if (sp.months >= 12) {
                System.out.println(
                        "LONG subscription: " + sp.months + " months for " + sp.sku
                );
            }
        }

        // 4) GiftCard
        else if (p instanceof GiftCard) {
            GiftCard gc = (GiftCard) p; // downcast

            System.out.println(
                    "GiftCard ready to redeem: " + gc.amount + " for " + gc.sku
            );
        }
    }

    void printExtraInfo(Product p) {

        if (p instanceof Discountable) {
            Discountable d = (Discountable) p;
            double discountedPrice = d.applyDiscount(10);
            System.out.println("10% endirimli qiymet: " + discountedPrice);

        } else if (p instanceof Shippable) {
            Shippable sh = (Shippable) p;
            double discountedPrice = sh.shippingCost();
            System.out.println(sh.shippingCost());
        }
    }

    void processCart(Cart cart) {

        for (int i = 0; i < cart.size; i++) {
            Product p = cart.items[i];
            applySpecialRules(p);
            try {
                Validator.validate(p);
            } catch (ValidationException e) {
                System.out.println("VALIDATION ERROR for " + p.shortInfo() + ": " + e.getMessage());
                continue; // bu product-u skip et, digərlərinə davam et
            }

            try {

                p.reserve(1);


                printExtraInfo(p);

                if (p instanceof Discountable) {
                    ((Discountable) p).applyDiscount(10);
                }

            } catch (OutOfStockException e) {
                System.out.println("OUT OF STOCK: " + e.getMessage());

            } catch (InvalidDiscountException e) {
                System.out.println("DISCOUNT ERROR: " + e.getMessage());

            } catch (RuntimeException e) {
                System.out.println("RUNTIME ERROR: " + e.getMessage());
            }
        }


        System.out.println("TOTAL: " + cart.total());
    }
}

