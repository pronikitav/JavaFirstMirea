package Pr18;

public class Exception1 {
    public void demo1() {
        System.out.println(2 / 0);
    }

    public void demo2() {
        System.out.println(2.0 / 0.0);
    }

    public void demo3() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Попытка деления на ноль");
        }
    }

    public static void main(String[] args) {
        Exception1 ex = new Exception1();
        System.out.println("Шаг 2: дробное деление на ноль");
        ex.demo2();
        System.out.println("Шаг 3: деление на ноль с try-catch");
        ex.demo3();
        System.out.println("Шаг 1: деление на ноль без обработки");
        ex.demo1();
        System.out.println("Эта строка не напечатается");
    }
}