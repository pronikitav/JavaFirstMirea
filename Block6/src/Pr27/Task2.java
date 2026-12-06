package Pr27;

public class Task2 {
    public static void main(String[] args) {
        hashtab.hashtabInit();

        String[] keys = {"apple", "banana", "cherry", "date", "elderberry",
                "fig", "grape", "honeydew", "kiwi", "lemon"};

        for (int i = 0; i < keys.length; i++) {
            hashtab.hashtabAdd(keys[i], (i + 1) * 10);
        }

        System.out.println("Содержимое хеш-таблицы:");
        hashtab.hashtabPrint();
    }
}
