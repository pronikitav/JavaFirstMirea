package Pr27;

import java.util.PriorityQueue;

public class Task4 {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        int[] values = {42, 7, 19, 3, 56, 11, 28, 1, 35, 14};
        for (int v : values) {
            queue.add(v);
        }

        System.out.println("Размер очереди: " + queue.size());
        System.out.println("Голова очереди (peek): " + queue.peek());

        System.out.println("Извлекаем 4 элемента:");
        for (int i = 0; i < 4; i++) {
            System.out.println(queue.poll());
        }

        System.out.println("Осталось элементов: " + queue.size());
        System.out.println("Новая голова очереди: " + queue.peek());
    }
}