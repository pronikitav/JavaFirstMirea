package Pr19;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OnlineOrder {
    static Map<String, String> clients = new HashMap<>();

    static void placeOrder(String fio, String inn) throws InvalidInnException {
        InnValidator.check(inn);
        String registered = clients.get(fio.toLowerCase());
        if (registered == null) {
            throw new InvalidInnException("Клиент не найден в базе: " + fio);
        }
        if (!registered.equals(inn)) {
            throw new InvalidInnException("ИНН " + inn + " не принадлежит клиенту " + fio);
        }
        System.out.println("Заказ оформлен для клиента " + fio + ", ИНН " + inn);
    }

    public static void main(String[] args) {
        clients.put("иванов иван иванович", "500100732259");
        clients.put("петров пётр петрович", "781122334436");
        Scanner sc = new Scanner(System.in);
        boolean done = false;
        while (!done) {
            System.out.print("ФИО: ");
            String fio = sc.nextLine().trim();
            System.out.print("ИНН: ");
            String inn = sc.nextLine().trim();
            try {
                placeOrder(fio, inn);
                done = true;
            } catch (InvalidInnException e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Заказ не оформлен, повторите ввод");
            }
        }
    }
}