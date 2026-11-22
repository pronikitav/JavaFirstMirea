package Pr18;

public class ThrowsDemo6 {
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Перехвачено в printMessage: " + e.getMessage());
        }
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("ключ равен null в методе getDetails");
        }
        return "данные для " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo6 d = new ThrowsDemo6();

        d.printMessage("abc");
        d.printMessage(null);

        System.out.println("Программа успешно завершилась и не сломалась");
    }
}
