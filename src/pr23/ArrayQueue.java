package pr23;

public class ArrayQueue {
    private int capacity = 5;
    private Object[] elements = new Object[capacity];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public void enqueue(Object element) {
        if (size == capacity) throw new RuntimeException("Очередь переполнена");
        elements[tail] = element;
        tail = (tail + 1) % capacity;
        size++;
    }

    public Object element() {
        if (isEmpty()) throw new RuntimeException("Очередь пуста");
        return elements[head];
    }

    public Object dequeue() {
        Object el = element();
        head = (head + 1) % capacity;
        size--;
        return el;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() { size = 0; head = 0; tail = 0; }
}
