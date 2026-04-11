package Lesson27;

import java.util.Objects;

public class MyHashMap <K, V>{



    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V>[] buckets;
    private int capacity;
    private int size;


    public MyHashMap(int capacity) {
        this.capacity = capacity;
        this.buckets = new Node[capacity];
    }

    // ---------------- PUT ----------------
    public void put(K key, V value) {
        int index = getIndex(key);

        Node<K, V> head = buckets[index];

        // если бакет пустой
        if (head == null) {
            buckets[index] = new Node<>(key, value);
            size++;
            return;
        }

        Node<K, V> current = head;

        while (true) {
            //
            if (Objects.equals(current.key, key)) {
                current.value = value;
                return;
            }

            if (current.next == null) {
                break;
            }

            current = current.next;
        }


        current.next = new Node<>(key, value);
        size++;
    }

    // ---------------- GET ----------------
    public V get(K key) {
        int index = getIndex(key);

        Node<K, V> current = buckets[index];

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    // ---------------- SIZE ----------------
    public int size() {
        return size;
    }

    // ---------------- SHOW ----------------
    public void showHashMap() {
        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");

            Node<K, V> current = buckets[i];

            while (current != null) {
                System.out.print("[" + current.key + " = " + current.value + "] -> ");
                current = current.next;
            }

            System.out.println("null");
        }
    }

    // --------------------------------
    private int getIndex(K key) {

        if (key == null) return 0;

        int hash = key.hashCode();
        hash ^= (hash >>> 16);

        return Math.abs(hash )%capacity;
    }
}
