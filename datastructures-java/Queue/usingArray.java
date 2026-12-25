class Queue {
    private final int[] arr;
    private int front = 0, rear = 0, size = 0;

    public Queue() { this(100); }
    public Queue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        arr = new int[capacity];
    }

    public void push(int val) {
        if (size == arr.length) throw new IllegalStateException("Queue overflow");
        arr[rear] = val;
        rear = (rear + 1) % arr.length;
        size++;
    }

    public int pop() {
        if (empty()) throw new NoSuchElementException("Queue underflow");
        int value = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return value;
    }

    public int front() {
        if (empty()) throw new NoSuchElementException("Queue is empty");
        return arr[front];
    }
    public int size() { return size; }
    public boolean empty() { return size == 0; }
}
