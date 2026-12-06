package Pr27;

public class Task3 {
    private static void find(String key) {
        Listnode node = hashtab.hashtabLookup(key);
        if (node != null) {
            System.out.println("Ключ " + key + " найден, значение = " + node.value);
        } else {
            System.out.println("Ключ " + key + " не найден");
        }
    }

    public static void main(String[] args) {
        hashtab.hashtabInit();

        String[] keys = {"apple", "banana", "cherry", "date", "elderberry",
                "fig", "grape", "honeydew", "kiwi", "lemon"};

        for (int i = 0; i < keys.length; i++) {
            hashtab.hashtabAdd(keys[i], (i + 1) * 10);
        }

        System.out.println("Поиск:");
        find("cherry");
        find("mango");

        System.out.println();
        System.out.println("Удаление ключа cherry: " + hashtab.hashtabDelete("cherry"));
        System.out.println("Удаление ключа mango: " + hashtab.hashtabDelete("mango"));

        System.out.println();
        System.out.println("Поиск после удаления:");
        find("cherry");

        System.out.println();
        System.out.println("Содержимое хеш-таблицы:");
        hashtab.hashtabPrint();
    }
}