class Stack:
    def __init__(self, capacity=100):
        if capacity <= 0:
            raise ValueError("Capacity must be positive")
        self.arr = [None] * capacity
        self.top_index = -1
        self.max_size = capacity

    def push(self, val):
        if self.top_index == self.max_size - 1:
            raise OverflowError("Stack overflow")
        self.top_index += 1
        self.arr[self.top_index] = val

    def pop(self):
        if self.empty():
            raise IndexError("Stack underflow")
        val = self.arr[self.top_index]
        self.top_index -= 1
        return val

    def top(self):
        if self.empty():
            raise IndexError("Stack is empty")
        return self.arr[self.top_index]

    def size(self):
        return self.top_index + 1

    def empty(self):
        return self.top_index == -1
