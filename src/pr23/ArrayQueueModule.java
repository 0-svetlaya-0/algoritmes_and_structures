package pr23;

// Инвариант: 0 <= size <= capacity
public class ArrayQueueModule {
    private static int capacity = 5;
    private static Object[] elements = new Object[capacity];
    private static int head = 0;
    private static int tail = 0;
    private static int size = 0;

    public static void enqueue(Object element) {
        if (size == capacity) {
            throw new RuntimeException("Очередь переполнена");
        }
        elements[tail] = element;
        tail = (tail + 1) % capacity;
        size++;
    }

    public static Object element() {
        if (isEmpty()) throw new RuntimeException("Очередь пуста");
        return elements[head];
    }

    public static Object dequeue() {
        Object el = element();
        head = (head + 1) % capacity;
        size--;
        return el;
    }

    public static int size() { return size; }
    public static boolean isEmpty() { return size == 0; }
    public static void clear() { size = 0; head = 0; tail = 0; }
}

