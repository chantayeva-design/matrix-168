package Lesson25;

public class MyArrayList<T> implements MyList <T> {
    private T[] array = (T[]) new Object[10];
    private int size = 0;

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return array[index];
    }

    @Override
    public boolean isEmpty() {
        return size==0;
    }

    @Override
    public void add(Object element) {
        if (size == array.length) {
            resize();
        }
        array[size]= (T) element;
        size++;
    }

    private void resize() {
        T[] newArray = (T[]) new Object[array.length * 2];

        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }

        array = newArray;
    }


    @Override
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        T removed = array[index];

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }

        array[size - 1] = null;
        size--;

        return removed;
    }

    @Override
    public int size() {
        return size;
    }
}
