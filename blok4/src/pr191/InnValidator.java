package Pr19;

public class InnValidator {
    public static void check(String inn) throws InvalidInnException {
        if (inn == null || inn.isEmpty()) {
            throw new InvalidInnException("ИНН не введён");
        }
        for (int i = 0; i < inn.length(); i++) {
            char c = inn.charAt(i);
            if (c < '0' || c > '9') {
                throw new InvalidInnException("ИНН должен состоять только из цифр: " + inn);
            }
        }
        if (inn.length() == 12) {
            int[] k1 = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
            int[] k2 = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
            if (control(inn, k1) != digit(inn, 10) || control(inn, k2) != digit(inn, 11)) {
                throw new InvalidInnException("Неверная контрольная сумма ИНН: " + inn);
            }
        } else if (inn.length() == 10) {
            int[] k = {2, 4, 10, 3, 5, 9, 4, 6, 8};
            if (control(inn, k) != digit(inn, 9)) {
                throw new InvalidInnException("Неверная контрольная сумма ИНН: " + inn);
            }
        } else {
            throw new InvalidInnException("ИНН должен содержать 10 или 12 цифр, введено: " + inn.length());
        }
    }

    private static int digit(String s, int i) {
        return s.charAt(i) - '0';
    }

    private static int control(String s, int[] k) {
        int sum = 0;
        for (int i = 0; i < k.length; i++) {
            sum += digit(s, i) * k[i];
        }
        return sum % 11 % 10;
    }
}