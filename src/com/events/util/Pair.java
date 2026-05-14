package com.events.util;

// Topic 9: Generic class with two type parameters
public class Pair<K, V> {

    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }

    // Addition on numeric types
    public static <T extends Number> double add(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    @Override
    public String toString() {
        return key + " : " + value;
    }
}
