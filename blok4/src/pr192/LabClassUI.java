package Pr19;

import java.util.Scanner;

public class LabClassUI {
    private interface MenuAction {
        void run();
    }

    private LabClass labClass = new LabClass();
    private Scanner sc = new Scanner(System.in);

    private void addStudent() {
        System.out.print("ФИО: ");
        String name = sc.nextLine();
        System.out.print("Средний балл: ");
        String text = sc.nextLine().replace(',', '.');
        try {
            double gpa = Double.parseDouble(text);
            labClass.add(new Student(name, gpa));
            System.out.println("Студент добавлен");
        } catch (EmptyStringException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: балл должен быть числом");
        }
    }

    private void findStudent() {
        System.out.print("ФИО для поиска: ");
        String name = sc.nextLine();
        try {
            Student s = labClass.findByName(name);
            System.out.println("Найден: " + s);
        } catch (EmptyStringException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (StudentNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void sortStudents() {
        labClass.sortByGpa();
        System.out.println("Отсортировано по среднему баллу (по убыванию)");
        showStudents();
    }

    private void showStudents() {
        if (labClass.getStudents().isEmpty()) {
            System.out.println("Список студентов пуст");
            return;
        }
        for (int i = 0; i < labClass.getStudents().size(); i++) {
            System.out.println((i + 1) + ". " + labClass.getStudents().get(i));
        }
    }

    public void start() {
        MenuAction[] actions = {this::addStudent, this::findStudent, this::sortStudents, this::showStudents};
        while (true) {
            System.out.println();
            System.out.println("1 - добавить студента");
            System.out.println("2 - найти студента по ФИО");
            System.out.println("3 - отсортировать по среднему баллу");
            System.out.println("4 - показать всех");
            System.out.println("0 - выход");
            String choice = sc.nextLine();
            if (choice.equals("0")) {
                break;
            }
            if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4")) {
                actions[Integer.parseInt(choice) - 1].run();
            } else {
                System.out.println("Нет такого пункта");
            }
        }
    }
}