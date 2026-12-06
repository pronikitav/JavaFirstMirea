package Pr27;

class Listnode {
    String key;
    int value;
    Listnode next;

    Listnode(String key, int value, Listnode next) {
        this.key = key;
        this.value = value;
        this.next = next;
    }
}

public class hashtab {
    public static final int HASHTAB_SIZE = 11;
    public static final int HASHTAB_MUL = 31;

    private static Listnode[] table = new Listnode[HASHTAB_SIZE];

    public static int hashtabHash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = h * HASHTAB_MUL + key.charAt(i);
        }
        return Math.floorMod(h, HASHTAB_SIZE);
    }

    public static void hashtabInit() {
        for (int i = 0; i < HASHTAB_SIZE; i++) {
            table[i] = null;
        }
    }

    public static void hashtabAdd(String key, int value) {
        Listnode node = hashtabLookup(key);
        if (node != null) {
            node.value = value;
            return;
        }
        int index = hashtabHash(key);
        table[index] = new Listnode(key, value, table[index]);
    }

    public static Listnode hashtabLookup(String key) {
        int index = hashtabHash(key);
        for (Listnode node = table[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                return node;
            }
        }
        return null;
    }

    public static boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        Listnode prev = null;
        for (Listnode node = table[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                if (prev == null) {
                    table[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                return true;
            }
            prev = node;
        }
        return false;
    }

    public static void hashtabPrint() {
        for (int i = 0; i < HASHTAB_SIZE; i++) {
            System.out.print("[" + i + "]:");
            for (Listnode node = table[i]; node != null; node = node.next) {
                System.out.print(" (" + node.key + ", " + node.value + ")");
            }
            System.out.println();
        }
    }
}