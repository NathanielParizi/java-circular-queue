public final class MyCircularQueue {
    private final int[] buffer;
    private int head;
    private int nextWrite;
    private int size;

    public MyCircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        buffer = new int[capacity];
    }

    public boolean enQueue(int value) {
        if (isFull()) return false;
        buffer[nextWrite] = value;
        nextWrite = advance(nextWrite);
        size++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) return false;
        head = advance(head);
        size--;
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : buffer[head];
    }

    public int Rear() {
        int last = nextWrite == 0 ? buffer.length - 1 : nextWrite - 1;
        return isEmpty() ? -1 : buffer[last];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == buffer.length;
    }

    private int advance(int index) {
        return index + 1 == buffer.length ? 0 : index + 1;
    }

    public static void main(String[] args) {
        MyCircularQueue queue = new MyCircularQueue(3);
        queue.enQueue(10);
        queue.enQueue(20);
        queue.enQueue(30);
        System.out.println(queue.enQueue(40));
        queue.deQueue();
        queue.enQueue(40);
        System.out.println(queue.Front());
        System.out.println(queue.Rear());
    }
}
