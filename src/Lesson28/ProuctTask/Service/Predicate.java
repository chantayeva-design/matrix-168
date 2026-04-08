package Lesson28.ProuctTask.Service;

import Lesson28.ProuctTask.model.Product;

@FunctionalInterface
public interface Predicate<T> {
    boolean test(T t);
    Predicate<Product> isExpensive = p -> p.finalPrice() > 100;
}
