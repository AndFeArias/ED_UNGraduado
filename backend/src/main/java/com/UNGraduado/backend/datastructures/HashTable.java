package com.UNGraduado.backend.datastructures;

import java.util.Objects;

/**
 * Hash table with separate chaining and automatic resizing.
 */
public class HashTable<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float MAX_LOAD_FACTOR = 0.75f;

    private Node<K, V>[] buckets;
    private int size;

    public HashTable() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public HashTable(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("La capacidad inicial debe ser mayor que cero.");
        }
        buckets = (Node<K, V>[]) new Node<?, ?>[initialCapacity];
    }

    public V put(K key, V value) {
        int index = indexFor(key, buckets.length);
        for (Node<K, V> node = buckets[index]; node != null; node = node.next) {
            if (Objects.equals(node.key, key)) {
                V previousValue = node.value;
                node.value = value;
                return previousValue;
            }
        }

        if (size + 1 > buckets.length * MAX_LOAD_FACTOR) {
            resize();
            index = indexFor(key, buckets.length);
        }

        buckets[index] = new Node<>(key, value, buckets[index]);
        size++;
        return null;
    }

    public V get(K key) {
        Node<K, V> node = findNode(key);
        return node == null ? null : node.value;
    }

    public boolean containsKey(K key) {
        return findNode(key) != null;
    }

    public V remove(K key) {
        int index = indexFor(key, buckets.length);
        Node<K, V> previous = null;
        Node<K, V> current = buckets[index];

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private Node<K, V> findNode(K key) {
        int index = indexFor(key, buckets.length);
        for (Node<K, V> node = buckets[index]; node != null; node = node.next) {
            if (Objects.equals(node.key, key)) {
                return node;
            }
        }
        return null;
    }

    private int indexFor(K key, int capacity) {
        int hash = key == null ? 0 : key.hashCode();
        return Math.floorMod(hash, capacity);
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        if (buckets.length > Integer.MAX_VALUE / 2) {
            throw new IllegalStateException("La tabla hash alcanzó su capacidad máxima.");
        }

        Node<K, V>[] expanded = (Node<K, V>[]) new Node<?, ?>[buckets.length * 2];
        for (Node<K, V> bucket : buckets) {
            Node<K, V> node = bucket;
            while (node != null) {
                Node<K, V> next = node.next;
                int index = indexFor(node.key, expanded.length);
                node.next = expanded[index];
                expanded[index] = node;
                node = next;
            }
        }
        buckets = expanded;
    }

    private static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        private Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
