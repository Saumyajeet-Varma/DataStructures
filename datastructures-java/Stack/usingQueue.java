import java.util.*;

class StackUsingQueue {
    private final Queue<Integer> queue = new ArrayDeque<>();

    public void push(int val) {
        int n = queue.size();
        queue.add(val);
        for (int i = 0; i < n; i++) queue.add(queue.remove());
    }
    public int pop() {
        if (queue.isEmpty()) throw new NoSuchElementException("Stack underflow");
        return queue.remove();
    }
    public int top() {
        if (queue.isEmpty()) throw new NoSuchElementException("Stack is empty");
        return queue.peek();
    }
    public int size() { return queue.size(); }
    public boolean empty() { return queue.isEmpty(); }
}
