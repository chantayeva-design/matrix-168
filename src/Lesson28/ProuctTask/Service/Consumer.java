package Lesson28.ProuctTask.Service;

import Lesson28.ProuctTask.model.Product;

@FunctionalInterface
public interface Consumer<T> {
    void accept(T t);
    Consumer<Product> printer = System.out::println;

}
