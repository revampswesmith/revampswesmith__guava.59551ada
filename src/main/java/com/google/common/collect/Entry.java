package com.google.common.collect;

public class Entry<K, V> {
    K key;
    V value;

    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        if (key != null && value != null) {
            return "key=" + key.toString() + ", value=" + value.toString();
        }
        return "null";
    }
}