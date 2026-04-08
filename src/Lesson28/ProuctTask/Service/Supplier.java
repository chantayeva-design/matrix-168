package Lesson28.ProuctTask.Service;

import Lesson28.ProuctTask.Enumlar.ProductCategory;
import Lesson28.ProuctTask.model.GiftCard;

public interface Supplier<T> {
    T get();
    Supplier<GiftCard> giftCardSupplier = () -> new GiftCard(14, "Gift Card 50", 50,
            ProductCategory.SERVICE,"PRD-4456", 135,50);

}
