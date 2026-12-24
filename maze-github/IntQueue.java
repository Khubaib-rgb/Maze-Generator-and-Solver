/** A simple array-based queue (first in, first out). */
public class IntQueue {
    private final int[] data;
    private int front = 0;
    private int rear = 0;

    public IntQueue(int capacity) { data = new int[capacity]; }

    public boolean isEmpty() { return front == rear; }

    public void add(int value) {
        if (rear == data.length) throw new IllegalStateException("Queue full");
        data[rear++] = value;
    }

    public int remove() {
        if (isEmpty()) throw new IllegalStateException("Queue empty");
        return data[front++];
    }
}
