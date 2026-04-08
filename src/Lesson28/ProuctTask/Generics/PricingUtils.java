package Lesson28.ProuctTask.Generics;

import Lesson20.Enumlar.ProductCategory;
import Lesson24.model.GiftCard;
import Lesson24.model.Product;

public class PricingUtils {
    public static <T extends Product> T maxByFinalPrice(T[] items){
        if (items == null || items.length == 0) {
            return null;
        }

        T max = items[0];

        for (int i = 1; i < items.length; i++) {
            if (items[i] != null &&
                    items[i].finalPrice() > max.finalPrice()) {
                max = items[i];
            }
        }

        return max;
    }
    public static double sumFinalPrices(java.util.List<? extends Product> items){
        if (items == null || items.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (Product product : items) {
            sum += product.finalPrice();
        }

        return sum;
    }

    public static void addDefaultGiftCard(java.util.List<? super GiftCard> list) {

        if (list == null) {
            return;
        }

        GiftCard defaultCard = new GiftCard(16562323, "DEFAULT-001",152.3,
                ProductCategory.SERVICE,
                "PRD-1001",12.36,100);

        list.add(defaultCard);
    }

}
