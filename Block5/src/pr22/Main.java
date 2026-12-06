import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите выражение в обратной польской записи (exit для выхода):");
        while (true) {
            String line = scanner.nextLine();
            if (line.trim().equalsIgnoreCase("exit")) {
                break;
            }
            try {
                System.out.println("Результат: " + RPNCalculator.evaluate(line));
            } catch (IllegalStateException | IllegalArgumentException | ArithmeticException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }
}