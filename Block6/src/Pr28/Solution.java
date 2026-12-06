package Pr28;

import java.util.HashMap;

public class Solution {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Пётр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Анна");
        map.put("Кузнецов", "Алексей");
        map.put("Попов", "Иван");
        map.put("Васильев", "Анна");
        map.put("Соколов", "Дмитрий");
        map.put("Михайлов", "Сергей");
        map.put("Новиков", "Ольга");
        return map;
    }

    public static int getSameFirstNameCount(HashMap<String, String> map, String name) {
        int count = 0;
        for (String firstName : map.values()) {
            if (firstName.equals(name)) {
                count++;
            }
        }
        return count;
    }

    public static int getSameLastNameCount(HashMap<String, String> map, String lastName) {
        int count = 0;
        for (String key : map.keySet()) {
            if (key.equals(lastName)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        HashMap<String, String> map = createMap();
        getSameFirstNameCount(map, "Иван");
        getSameLastNameCount(map, "Иванов");
    }
}