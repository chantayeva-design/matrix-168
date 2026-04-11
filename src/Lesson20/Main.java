package Lesson20;


import Lesson20.Enumlar.City;
import Lesson20.Enumlar.LicenseType;
import Lesson20.Enumlar.Platform;
import Lesson20.Enumlar.ProductCategory;
import Lesson20.model.DigitalProduct;
import Lesson20.model.PhysicalProduct;
import Lesson20.model.Product;

public class Main {
    public static void main(String[] args) {

        System.out.println(Currency.AZN.convert(Currency.EUR, 120));




//burda basqa ne olmalidir

        Product p1 = new DigitalProduct(
                123,
                "Photoshop",
                50,
                ProductCategory.SERVICE,
                100,
                LicenseType.BUSINESS,
                Platform.WINDOWS,
                "PRD-456",
                150);

        PhysicalProduct p2 = new PhysicalProduct(
                123,
                "Laptop",
                1200,
                ProductCategory.ELECTRONICS,
                2.5,
                true,
                "PRD-456",
                150);

         double price = p2.finalPrice(10, City.BAKU);
        System.out.println(price);













    }

}
















