package Pr20;

import java.io.Serializable;

public class BoundedTrio<T extends Comparable<T>, V extends Animal & Serializable, K extends Number> {
    private T first;
    private V second;
    private K third;

    public BoundedTrio(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public K getThird() {
        return third;
    }

    public int compareFirst(T other) {
        return first.compareTo(other);
    }

    public String getAnimalName() {
        return second.getName();
    }

    public double getThirdAsDouble() {
        return third.doubleValue();
    }

    public void printClassNames() {
        System.out.println("Класс первой переменной: " + first.getClass().getName());
        System.out.println("Класс второй переменной: " + second.getClass().getName());
        System.out.println("Класс третьей переменной: " + third.getClass().getName());
    }
}