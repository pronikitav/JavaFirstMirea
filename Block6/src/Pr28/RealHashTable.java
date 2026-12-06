package Pr28;

public class RealHashTable {
    private static class Node {
        double key;
        String value;
        Node next;

        Node(double key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final Node[] buckets;
    private final double min;
    private final double max;
    private int size;

    public RealHashTable(int capacity, double min, double max) {
        if (capacity <= 0 || !(min < max)) {
            throw new IllegalArgumentException("Некорректные параметры таблицы");
        }
        this.buckets = new Node[capacity];
        this.min = min;
        this.max = max;
    }

    public RealHashTable(int capacity) {
        this(capacity, 0.0, 1.0);
    }

    private int hash(double key) {
        if (!(key >= min && key < max)) {
            throw new IllegalArgumentException("Ключ " + key + " вне диапазона [" + min + ", " + max + ")");
        }
        int h = (int) ((key - min) / (max - min) * buckets.length);
        return Math.min(h, buckets.length - 1);
    }

    public void put(double key, String value) {
        int index = hash(key);
        for (Node node = buckets[index]; node != null; node = node.next) {
            if (node.key == key) {
                node.value = value;
                return;
            }
        }
        buckets[index] = new Node(key, value, buckets[index]);
        size++;
    }

    public String get(double key) {
        int index = hash(key);
        for (Node node = buckets[index]; node != null; node = node.next) {
            if (node.key == key) {
                return node.value;
            }
        }
        return null;
    }

    public boolean remove(double key) {
        int index = hash(key);
        Node prev = null;
        for (Node node = buckets[index]; node != null; node = node.next) {
            if (node.key == key) {
                if (prev == null) {
                    buckets[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                return true;
            }
            prev = node;
        }
        return false;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < buckets.length; i++) {
            sb.append("[").append(i).append("]:");
            for (Node node = buckets[i]; node != null; node = node.next) {
                sb.append(" (").append(node.key).append(" - ").append(node.value).append(")");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}