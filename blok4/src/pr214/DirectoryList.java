package Pr21;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DirectoryList {
    public static List<String> readDirectory(String path) {
        List<String> result = new ArrayList<>();
        File dir = new File(path);
        File[] files = dir.listFiles();
        if (files == null) {
            return result;
        }
        for (File f : files) {
            result.add(f.getName());
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Путь к каталогу: ");
        String path = sc.nextLine();
        List<String> names = readDirectory(path);
        if (names.isEmpty()) {
            System.out.println("Каталог пуст или не существует");
            return;
        }
        System.out.println("Всего элементов: " + names.size());
        int count = Math.min(5, names.size());
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + names.get(i));
        }
    }
}