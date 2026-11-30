package pr23;

public class LinkedQueue implements Queue {
    private static class Node {
        Object data;
        Node next;
        Node(Object data) { this.data = data; }
    }

    private Node head = null;
    private Node tail = null;
    private int size = 0;

    @Override
    public void enqueue(Object element) {
        Node newNode = new Node(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    @Override
    public Object element() {
        if (isEmpty()) throw new RuntimeException("Очередь пуста");
        return head.data;
    }

    @Override
    public Object dequeue() {
        Object data = element();
        head = head.next;
        if (head == null) tail = null;
        size--;
        return data;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() { head = null; tail = null; size = 0; }
}