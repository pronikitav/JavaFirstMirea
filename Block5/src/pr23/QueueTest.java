public class QueueTest {
    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("Тест не пройден: " + name);
        }
        System.out.println("OK: " + name);
    }

    private static boolean throwsIllegalState(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalStateException e) {
            return true;
        }
    }

    private static boolean throwsIllegalArgument(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    public static void main(String[] args) {
        testModule();
        testADT();
        testQueue();
        System.out.println("Все тесты пройдены");
    }

    private static void testModule() {
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty(), "Module: новая очередь пуста");
        check(throwsIllegalState(ArrayQueueModule::dequeue), "Module: dequeue на пустой очереди");
        check(throwsIllegalState(ArrayQueueModule::element), "Module: element на пустой очереди");
        check(throwsIllegalArgument(() -> ArrayQueueModule.enqueue(null)), "Module: enqueue(null)");
        for (int i = 0; i < 12; i++) {
            ArrayQueueModule.enqueue(i);
        }
        check(ArrayQueueModule.size() == 12, "Module: размер после 12 добавлений");
        check(ArrayQueueModule.element().equals(0), "Module: element возвращает первый");
        boolean order = true;
        for (int i = 0; i < 12; i++) {
            if (!ArrayQueueModule.dequeue().equals(i)) {
                order = false;
            }
        }
        check(order, "Module: порядок FIFO");
        check(ArrayQueueModule.isEmpty(), "Module: пуста после удаления всех");
        boolean circular = true;
        for (int i = 0; i < 30; i++) {
            ArrayQueueModule.enqueue(i);
            if (!ArrayQueueModule.dequeue().equals(i)) {
                circular = false;
            }
        }
        check(circular, "Module: циклический переход через край массива");
        ArrayQueueModule.enqueue(1);
        ArrayQueueModule.enqueue(2);
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty() && ArrayQueueModule.size() == 0, "Module: clear");
    }

    private static void testADT() {
        ArrayQueueADT q = new ArrayQueueADT();
        check(ArrayQueueADT.isEmpty(q), "ADT: новая очередь пуста");
        check(throwsIllegalState(() -> ArrayQueueADT.dequeue(q)), "ADT: dequeue на пустой очереди");
        check(throwsIllegalState(() -> ArrayQueueADT.element(q)), "ADT: element на пустой очереди");
        check(throwsIllegalArgument(() -> ArrayQueueADT.enqueue(q, null)), "ADT: enqueue(null)");
        for (int i = 0; i < 12; i++) {
            ArrayQueueADT.enqueue(q, i);
        }
        check(ArrayQueueADT.size(q) == 12, "ADT: размер после 12 добавлений");
        check(ArrayQueueADT.element(q).equals(0), "ADT: element возвращает первый");
        boolean order = true;
        for (int i = 0; i < 12; i++) {
            if (!ArrayQueueADT.dequeue(q).equals(i)) {
                order = false;
            }
        }
        check(order, "ADT: порядок FIFO");
        check(ArrayQueueADT.isEmpty(q), "ADT: пуста после удаления всех");
        boolean circular = true;
        for (int i = 0; i < 30; i++) {
            ArrayQueueADT.enqueue(q, i);
            if (!ArrayQueueADT.dequeue(q).equals(i)) {
                circular = false;
            }
        }
        check(circular, "ADT: циклический переход через край массива");
        ArrayQueueADT.enqueue(q, 1);
        ArrayQueueADT.clear(q);
        check(ArrayQueueADT.isEmpty(q), "ADT: clear");
        ArrayQueueADT other = new ArrayQueueADT();
        ArrayQueueADT.enqueue(other, 7);
        check(ArrayQueueADT.isEmpty(q) && ArrayQueueADT.size(other) == 1, "ADT: очереди независимы");
    }

    private static void testQueue() {
        ArrayQueue q = new ArrayQueue();
        check(q.isEmpty(), "Queue: новая очередь пуста");
        check(throwsIllegalState(q::dequeue), "Queue: dequeue на пустой очереди");
        check(throwsIllegalState(q::element), "Queue: element на пустой очереди");
        check(throwsIllegalArgument(() -> q.enqueue(null)), "Queue: enqueue(null)");
        for (int i = 0; i < 12; i++) {
            q.enqueue(i);
        }
        check(q.size() == 12, "Queue: размер после 12 добавлений");
        check(q.element().equals(0), "Queue: element возвращает первый");
        boolean order = true;
        for (int i = 0; i < 12; i++) {
            if (!q.dequeue().equals(i)) {
                order = false;
            }
        }
        check(order, "Queue: порядок FIFO");
        check(q.isEmpty(), "Queue: пуста после удаления всех");
        boolean circular = true;
        for (int i = 0; i < 30; i++) {
            q.enqueue(i);
            if (!q.dequeue().equals(i)) {
                circular = false;
            }
        }
        check(circular, "Queue: циклический переход через край массива");
        q.enqueue(1);
        q.clear();
        check(q.isEmpty(), "Queue: clear");
        ArrayQueue other = new ArrayQueue();
        other.enqueue(7);
        check(q.isEmpty() && other.size() == 1, "Queue: очереди независимы");
    }
}
