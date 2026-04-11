package Lesson28.ProuctTask.Service;

import Lesson28.ProuctTask.model.Product;

@FunctionalInterface
public interface Function<T, R> {
    R apply(T t);

    Function<Product, String> toSku = Product::shortInfo;
}
