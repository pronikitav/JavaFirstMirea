package Pr18;

public class ThrowsDemo5 {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("Обрабатываем ключ " + key);
    }

    public void getDetailsSafe(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetailsSafe");
            }
            System.out.println("Обрабатываем ключ " + key);
        } catch (NullPointerException e) {
            System.out.println("Исключение перехвачено внутри метода: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThrowsDemo5 d = new ThrowsDemo5();
        d.getDetails("abc");
        d.getDetailsSafe(null);
        System.out.println("Теперь вызов без обработки:");
        d.getDetails(null);
        System.out.println("Эта строка не напечатается");
    }
}