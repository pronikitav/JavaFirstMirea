package Pr18;

import java.util.Scanner;

public class Exception2 {
    static Scanner myScanner = new Scanner(System.in);

    public void exceptionDemo() {
        System.out.print("Enter an integer ");
        String intString = myScanner.next();
        int i = Integer.parseInt(intString);
        System.out.println(2 / i);
    }

    public void exceptionDemoSafe() {
        System.out.print("Enter an integer ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Это не целое число: " + intString);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль невозможно");
        }
    }

    public static void main(String[] args) {
        Exception2 ex = new Exception2();
        System.out.print("1 - без обработки, 2 - с обработкой (4 запуска): ");
        String mode = myScanner.next();
        if (mode.equals("1")) {
            ex.exceptionDemo();
        } else {
            for (int k = 0; k < 4; k++) {
                ex.exceptionDemoSafe();
            }
        }
    }
}