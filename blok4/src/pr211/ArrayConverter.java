package Pr21;

import java.util.ArrayList;
import java.util.List;

public class ArrayConverter {
    public static <T> List<T> arrayToList(T[] array) {
        List<T> list = new ArrayList<>();
        for (T item : array) {
            list.add(item);
        }
        return list;
    }

    public static List<Integer> arrayToList(int[] array) {
        List<Integer> list = new ArrayList<>();
        for (int item : array) {
            list.add(item);
        }
        return list;
    }

    public static List<Double> arrayToList(double[] array) {
        List<Double> list = new ArrayList<>();
        for (double item : array) {
            list.add(item);
        }
        return list;
    }

    public static void main(String[] args) {
        String[] words = {"один", "два", "три"};
        Integer[] numbers = {10, 20, 30};
        int[] primitives = {1, 2, 3, 4};
        double[] doubles = {1.5, 2.5};

        List<String> list1 = arrayToList(words);
        List<Integer> list2 = arrayToList(numbers);
        List<Integer> list3 = arrayToList(primitives);
        List<Double> list4 = arrayToList(doubles);

        System.out.println(list1);
        System.out.println(list2);
        System.out.println(list3);
        System.out.println(list4);
    }
}