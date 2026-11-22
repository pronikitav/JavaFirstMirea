package Pr18;

import java.util.Scanner;

public class ThrowsDemo8 {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        while (true) {
            System.out.print("Введите ключ: ");
            String key = myScanner.nextLine();
            try {
                printDetails(key);
                break;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте ещё раз.");
            }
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
        ThrowsDemo8 d = new ThrowsDemo8();
        d.getKey();
        System.out.println("Готово");
    }
}
