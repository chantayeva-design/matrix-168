package Lesson28.ProuctTask.Generics;

public class Box<T> {

    private T item;

    public void put(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }

    public boolean isEmpty() {
        return item == null;
    }

    public void set(T s) {
    }
}
