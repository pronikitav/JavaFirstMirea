public class ArrayQueueModule {
    private static Object[] elements = new Object[5];
    private static int head = 0;
    private static int size = 0;

    public static void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    public static Object element() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    public static Object dequeue() {
        Object result = element();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        elements = new Object[5];
        head = 0;
        size = 0;
    }

    private static void ensureCapacity(int capacity) {
        if (capacity <= elements.length) {
            return;
        }
        Object[] newElements = new Object[2 * elements.length];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
    }
}