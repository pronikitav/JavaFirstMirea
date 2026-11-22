package Pr21;

import java.util.Arrays;

public class ArrayStore<T> {
    private T[] array;

    public ArrayStore(T[] array) {
        this.array = array;
    }

    public T get(int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Индекс " + index + ", размер массива " + array.length);
        }
        return array[index];
    }

    public void set(int index, T value) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Индекс " + index + ", размер массива " + array.length);
        }
        array[index] = value;
    }

    public int size() {
        return array.length;
    }

    public static <E> E getElement(E[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Индекс " + index + ", размер массива " + arr.length);
        }
        return arr[index];
    }

    public String toString() {
        return Arrays.toString(array);
    }
}