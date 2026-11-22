package Pr20;

public class Trio<T, V, K> {
    private T first;
    private V second;
    private K third;

    public Trio(T first, V second, K third) {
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

    public void printClassNames() {
        System.out.println("Класс первой переменной: " + first.getClass().getName());
        System.out.println("Класс второй переменной: " + second.getClass().getName());
        System.out.println("Класс третьей переменной: " + third.getClass().getName());
    }
}