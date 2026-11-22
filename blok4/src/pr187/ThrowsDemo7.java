package Pr18;

import java.util.Scanner;

public class ThrowsDemo7 {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        String key = myScanner.nextLine();
        try {
            printDetails(key);
        } catch (Exception e) {
            System.out.println("Ошибка перехвачена в getKey: " + e.getMessage());
        }
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Ключ задан как пустая строка");
        }
        return "данные для " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo7 d = new ThrowsDemo7();
        d.getKey();
    }
}
