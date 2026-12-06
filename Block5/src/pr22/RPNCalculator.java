public class RPNCalculator {
    public static double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустое выражение");
        }
        String[] tokens = expression.trim().split("\\s+");
        Stack stack = new Stack(tokens.length);
        for (String token : tokens) {
            switch (token) {
                case "+": {
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(a + b);
                    break;
                }
                case "-": {
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(a - b);
                    break;
                }
                case "*": {
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(a * b);
                    break;
                }
                case "/": {
                    double b = stack.pop();
                    double a = stack.pop();
                    if (b == 0) {
                        throw new ArithmeticException("Деление на ноль");
                    }
                    stack.push(a / b);
                    break;
                }
                default:
                    if (!token.matches("-?\\d+(\\.\\d+)?")) {
                        throw new IllegalArgumentException("Недопустимый символ: " + token);
                    }
                    stack.push(Double.parseDouble(token));
            }
        }
        if (stack.getSize() != 1) {
            throw new IllegalArgumentException("Некорректное выражение: лишние операнды");
        }
        return stack.pop();
    }
}