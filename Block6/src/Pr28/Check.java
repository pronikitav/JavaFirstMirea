package Pr28;

import java.util.HashMap;

public class Check {
    public static void main(String[] args) {
        HashMap<String, String> map = Solution.createMap();
        System.out.println("Размер словаря: " + map.size());
        System.out.println("Имя Иван: " + Solution.getSameFirstNameCount(map, "Иван"));
        System.out.println("Имя Анна: " + Solution.getSameFirstNameCount(map, "Анна"));
        System.out.println("Имя Ольга: " + Solution.getSameFirstNameCount(map, "Ольга"));
        System.out.println("Имя Борис: " + Solution.getSameFirstNameCount(map, "Борис"));
        System.out.println("Фамилия Иванов: " + Solution.getSameLastNameCount(map, "Иванов"));
        System.out.println("Фамилия Борисов: " + Solution.getSameLastNameCount(map, "Борисов"));
    }
}