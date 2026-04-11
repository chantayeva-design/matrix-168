package Lesson25;

public interface MyList<T> {
    T get(int index);

    boolean isEmpty();

    void add(T element);

    T remove(int index);

    int size();
}
