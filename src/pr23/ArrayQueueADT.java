package pr23;


public class ArrayQueueADT {
    private int capacity = 5;
    private Object[] elements = new Object[capacity];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public static void enqueue(ArrayQueueADT q, Object element) {
        if (q.size == q.capacity) throw new RuntimeException("Очередь переполнена");
        q.elements[q.tail] = element;
        q.tail = (q.tail + 1) % q.capacity;
        q.size++;
    }

    public static Object element(ArrayQueueADT q) {
        if (isEmpty(q)) throw new RuntimeException("Очередь пуста");
        return q.elements[q.head];
    }

    public static Object dequeue(ArrayQueueADT q) {
        Object el = element(q);
        q.head = (q.head + 1) % q.capacity;
        q.size--;
        return el;
    }

    public static int size(ArrayQueueADT q) { return q.size; }
    public static boolean isEmpty(ArrayQueueADT q) { return q.size == 0; }
    public static void clear(ArrayQueueADT q) { q.size = 0; q.head = 0; q.tail = 0; }
}
