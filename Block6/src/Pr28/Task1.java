package Pr28;

import java.util.HashSet;
import java.util.TreeSet;

public class Task1 {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("geeks");
        hashSet.add("practice");
        hashSet.add("contribute");
        hashSet.add("ide");

        System.out.println("HashSet: " + hashSet);

        TreeSet<String> treeSet = new TreeSet<>(hashSet);

        System.out.println("TreeSet: " + treeSet);
        System.out.println("Первый элемент: " + treeSet.first());
        System.out.println("Последний элемент: " + treeSet.last());
    }
}
