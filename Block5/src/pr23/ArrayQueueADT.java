public class ArrayQueueADT {
    private Object[] elements = new Object[5];
    private int head = 0;
    private int size = 0;

    public static void enqueue(ArrayQueueADT queue, Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        ensureCapacity(queue, queue.size + 1);
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    public static Object element(ArrayQueueADT queue) {
        if (queue.size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    public static Object dequeue(ArrayQueueADT queue) {
        Object result = element(queue);
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    public static void clear(ArrayQueueADT queue) {
        queue.elements = new Object[5];
        queue.head = 0;
        queue.size = 0;
    }

    private static void ensureCapacity(ArrayQueueADT queue, int capacity) {
        if (capacity <= queue.elements.length) {
            return;
        }
        Object[] newElements = new Object[2 * queue.elements.length];
        for (int i = 0; i < queue.size; i++) {
            newElements[i] = queue.elements[(queue.head + i) % queue.elements.length];
        }
        queue.elements = newElements;
        queue.head = 0;
    }
}