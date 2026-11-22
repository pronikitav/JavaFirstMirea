package Pr21;

public class ArrayStoreTest {
    public static void main(String[] args) {
        ArrayStore<Integer> ints = new ArrayStore<>(new Integer[]{5, 10, 15});
        ArrayStore<Long> longs = new ArrayStore<>(new Long[]{100L, 200L});
        ArrayStore<String> strings = new ArrayStore<>(new String[]{"a", "b", "c", "d"});
        ArrayStore<Double> doubles = new ArrayStore<>(new Double[]{1.5, 2.5});

        System.out.println(ints + " " + longs + " " + strings + " " + doubles);

        int x = ints.get(1);
        long y = longs.get(0);
        String s = strings.get(3);
        System.out.println(x + " " + y + " " + s);

        strings.set(0, "новый");
        System.out.println(strings);

        Integer[] raw = {7, 8, 9};
        System.out.println(ArrayStore.getElement(raw, 2));

        try {
            ints.get(10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}