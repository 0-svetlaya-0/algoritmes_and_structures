package pr23;

public class Main {
    public static void main(String[] args) {
        System.out.println("ArrayQueue");
        ArrayQueue q1 = new ArrayQueue();
        q1.enqueue("A");
        q1.enqueue("B");
        q1.enqueue("C");
        System.out.println("Размер: " + q1.size());
        System.out.println("Первый: " + q1.element());
        System.out.println("Удален: " + q1.dequeue());
        System.out.println("Новый первый: " + q1.element());

        System.out.println("\nLinkedQueue");
        Queue q2 = new LinkedQueue();
        q2.enqueue(10);
        q2.enqueue(20);
        q2.enqueue(30);
        System.out.println("Размер: " + q2.size());
        System.out.println("Первый: " + q2.element());
        System.out.println("Удален: " + q2.dequeue());
        System.out.println("Новый первый: " + q2.element());

        System.out.println("\nArrayQueueModule");
        ArrayQueueModule.enqueue("X");
        ArrayQueueModule.enqueue("Y");
        System.out.println("Размер: " + ArrayQueueModule.size());
        System.out.println("Удален: " + ArrayQueueModule.dequeue());
        System.out.println("Новый первый: " + ArrayQueueModule.element());

        System.out.println("\nArrayQueueADT");
        ArrayQueueADT q4 = new ArrayQueueADT();

        ArrayQueueADT.enqueue(q4, "Первый");
        ArrayQueueADT.enqueue(q4, "Второй");

        System.out.println("Размер: " + ArrayQueueADT.size(q4));
        System.out.println("Первый: " + ArrayQueueADT.element(q4));
        System.out.println("Удален: " + ArrayQueueADT.dequeue(q4));
        System.out.println("Новый первый: " + ArrayQueueADT.element(q4));
    }
}
