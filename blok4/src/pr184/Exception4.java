package Pr18;

import java.util.Scanner;

public class Exception4 {
    static Scanner myScanner = new Scanner(System.in);

    public void exceptionDemo() {
        System.out.print("Введите целое число ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Это не целое число: " + intString);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль невозможно");
        } finally {
            System.out.println("Блок finally выполнен");
        }
    }

    public static void main(String[] args) {
        Exception4 ex = new Exception4();
        for (int k = 0; k < 4; k++) {
            ex.exceptionDemo();
        }
    }
}