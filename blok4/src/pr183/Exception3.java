package Pr18;

import java.util.Scanner;


public class Exception3 {
    static Scanner myScanner = new Scanner(System.in);

    public void exceptionDemo() {
        System.out.print("Введите целое число ");
        String intString = myScanner.next();
        int[] data = {10, 20};
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
            System.out.println(data[i]);
        } catch (NumberFormatException e) {
            System.out.println("Это не целое число: " + intString);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль невозможно");
        } catch (Exception e) {
            System.out.println("Общее исключение: " + e);
        }
    }

    public static void main(String[] args) {
        Exception3 ex = new Exception3();
        for (int k = 0; k < 5; k++) {
            ex.exceptionDemo();
        }
    }
}