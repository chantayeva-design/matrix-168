package Lesson28.ProuctTask.Generics;

import Lesson24.model.Product;

public class InMemoryRepository <T extends Product> {

    T[] storage;
    int size;
    public InMemoryRepository() {
        storage = (T[]) new Product[10];

        size = 0;
    }

    public void save(T product) {
        if (size >= storage.length) {
            System.out.println("Storage is full");
            return;
        }
        storage[size] = product;
        size++;
    }

    public T findBySku(String sku) {
        for (int i = 0; i < size; i++) {
            if (storage[i].getSku().equals(sku)) {
                return storage[i];
            }
        }
        return null;
    }

    public T[] findAll() {
        T[] result = (T[]) new Product[size];
        for (int i = 0; i < size; i++) {
            result[i] = storage[i];
        }
        return result;
    }

}
