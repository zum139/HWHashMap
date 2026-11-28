//by Нихельман Борис
package org.testtest;

import java.util.Objects;

public class SimpleHashMap<K, V> {

    private final int n = 8;
    private final int m = 8;
    private final Node<K, V>[][] cell = new Node[n][m];

    public void put(K key, V value) {
        int bucketIndex = key.hashCode() % n;

        for (int j = 0; j < m; j++) {
            Node<K, V> current = cell[bucketIndex][j];

            if (current == null) {
                cell[bucketIndex][j] = new Node<>(key, value);
                return;
            }

            if (Objects.equals(current.key, key)) {
                current.value = value;
                return;
            }
        }
    }

    public V get(K key) {
        int bucketIndex = key.hashCode() % n;

        for (int j = 0; j < m; j++) {
            Node<K, V> current = cell[bucketIndex][j];
            if (current == null) {
                return null;
            }
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
        }
        return null;
    }

    public V remove(K key) {
        int bucketIndex = (key == null) ? 0 : Math.abs(key.hashCode() % n);

        for (int j = 0; j < m; j++) {
            Node<K, V> current = cell[bucketIndex][j];

            if (current == null) {
                return null;
            }

            if (Objects.equals(current.key, key)) {
                V oldValue = current.value;

                for (int k = j; k < m - 1; k++) {
                    cell[bucketIndex][k] = cell[bucketIndex][k + 1];
                }
                cell[bucketIndex][m - 1] = null;

                return oldValue;
            }
        }
        return null;
    }


    private static class Node<K, V> {
        final K key;
        V value;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}