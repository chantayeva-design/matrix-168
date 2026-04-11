package Lesson28.ProuctTask.Service;

import Lesson28.ProuctTask.model.Product;

@FunctionalInterface
public interface ProductRule {
    boolean test(Product p);
    ProductRule isDigital = p -> p.getType().equals("DIGITAL");
    ProductRule hasStock = p -> p.getStock() > 0;

}
