package Lesson26;

public class MyQueue <E>{
    private Node<E> head;
    private Node<E> tail;
    private int size = 0;

    // Node class
    private static class Node<E> {
        E data;
        Node<E> next;
        Node(E data) {
            this.data = data;
        }
    }


    public void add(E element) {
        Node<E> newNode = new Node<>(element);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }


    public E poll() {
        if (head == null) {
            return null;
        }

        E removedData = head.data;
        head = head.next;

        //son element olanda
        if (head == null) {
            tail = null;
        }

        size--;
        return removedData;
    }


    public E peek() {
        if (head == null) {
            return null;
        }
        return head.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
