package lab9.task2;

public class RingBuffer<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
    }

    private Node<T> head; // Головний елемент (читання)
    private Node<T> tail; // Кінцевий елемент (запис)

    public RingBuffer(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Ємність буфера має бути >= 1.");
        }

        // Будуємо зв'язний список з (capacity + 1) вузлів, замкнений у кільце.
        // Зайвий вузол дозволяє розрізняти порожній (head == tail) і повний (tail.next == head) стани.
        Node<T> first = new Node<>();
        Node<T> current = first;
        for (int i = 0; i < capacity; i++) {
            Node<T> nextNode = new Node<>();
            current.next = nextNode;
            current = nextNode;
        }
        current.next = first; // Замикаємо список у кільце

        this.head = first;
        this.tail = first;
    }

    public synchronized boolean isEmpty() {
        return head == tail;
    }

    public synchronized boolean isFull() {
        return tail.next == head;
    }

    public synchronized void put(T item) throws InterruptedException {
        while (isFull()) {
            wait();
        }
        tail.value = item;
        tail = tail.next;
        notifyAll();
    }

    public synchronized T take() throws InterruptedException {
        while (isEmpty()) {
            wait();
        }
        T item = head.value;
        head.value = null; // Допомагаємо GC очистити посилання
        head = head.next;
        notifyAll();
        return item;
    }
}