package Pr28;

public class Task3 {
    public static void main(String[] args) {
        RealHashTable table = new RealHashTable(10);

        table.put(0.12, "a");
        table.put(0.15, "b");
        table.put(0.30, "c");
        table.put(0.55, "d");
        table.put(0.78, "e");
        table.put(0.91, "f");

        System.out.println("Размер: " + table.size());
        System.out.print(table);

        System.out.println("get(0.15) = " + table.get(0.15));
        System.out.println("get(0.99) = " + table.get(0.99));

        System.out.println("remove(0.12) = " + table.remove(0.12));
        System.out.println("remove(0.12) = " + table.remove(0.12));

        table.put(0.15, "обновлено");
        System.out.println("Размер: " + table.size());
        System.out.print(table);

        try {
            table.put(1.5, "x");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        RealHashTable wide = new RealHashTable(5, 0.0, 100.0);
        wide.put(3.14, "pi");
        wide.put(2.71, "e");
        wide.put(42.0, "answer");
        wide.put(99.9, "max");
        System.out.println("Таблица с диапазоном [0; 100):");
        System.out.print(wide);
    }
}