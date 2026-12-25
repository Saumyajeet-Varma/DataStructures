import java.util.*;

class QueueUsingTwoStacksPushCostly {
    private final Deque<Integer> stack1 = new ArrayDeque<>(), stack2 = new ArrayDeque<>();

    public void push(int val) {
        while (!stack1.isEmpty()) stack2.push(stack1.pop());
        stack1.push(val);
        while (!stack2.isEmpty()) stack1.push(stack2.pop());
    }
    public int pop() {
        if (stack1.isEmpty()) throw new NoSuchElementException("Queue underflow");
        return stack1.pop();
    }
    public int front() {
        if (stack1.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return stack1.peek();
    }
    public int size() { return stack1.size(); }
    public boolean empty() { return stack1.isEmpty(); }
}

class QueueUsingTwoStacksPopCostly {
    private final Deque<Integer> input = new ArrayDeque<>(), output = new ArrayDeque<>();
    public void push(int val) { input.push(val); }

    private void transfer() {
        if (output.isEmpty()) while (!input.isEmpty()) output.push(input.pop());
    }
    public int pop() {
        transfer();
        if (output.isEmpty()) throw new NoSuchElementException("Queue underflow");
        return output.pop();
    }
    public int front() {
        transfer();
        if (output.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return output.peek();
    }
    public int size() { return input.size() + output.size(); }
    public boolean empty() { return input.isEmpty() && output.isEmpty(); }
}
