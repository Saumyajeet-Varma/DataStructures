import java.util.*;

class Stack {
    private final int[] arr;
    private int top = -1;

    public Stack() { this(100); }
    public Stack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        arr = new int[capacity];
    }

    public void push(int val) {
        if (top == arr.length - 1) throw new IllegalStateException("Stack overflow");
        arr[++top] = val;
    }
    public int pop() {
        if (empty()) throw new NoSuchElementException("Stack underflow");
        return arr[top--];
    }
    public int top() {
        if (empty()) throw new NoSuchElementException("Stack is empty");
        return arr[top];
    }
    public int size() { return top + 1; }
    public boolean empty() { return top == -1; }
}
