from collections import deque


class StackUsingQueue:
    def __init__(self):
        self.queue = deque()

    def push(self, val):
        n = len(self.queue)
        self.queue.append(val)
        for _ in range(n):
            self.queue.append(self.queue.popleft())

    def pop(self):
        if not self.queue:
            raise IndexError("Stack underflow")
        return self.queue.popleft()

    def top(self):
        if not self.queue:
            raise IndexError("Stack is empty")
        return self.queue[0]

    def size(self):
        return len(self.queue)

    def empty(self):
        return not self.queue
