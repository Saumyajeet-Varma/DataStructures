class Queue:
    def __init__(self, capacity=100):
        if capacity <= 0:
            raise ValueError("Capacity must be positive")
        self.arr = [None] * capacity
        self.front_index = self.rear = self.curr_size = 0
        self.max_size = capacity

    def push(self, val):
        if self.curr_size == self.max_size:
            raise OverflowError("Queue overflow")
        self.arr[self.rear] = val
        self.rear = (self.rear + 1) % self.max_size
        self.curr_size += 1

    def pop(self):
        if self.empty():
            raise IndexError("Queue underflow")
        val = self.arr[self.front_index]
        self.front_index = (self.front_index + 1) % self.max_size
        self.curr_size -= 1
        return val

    def front(self):
        if self.empty():
            raise IndexError("Queue is empty")
        return self.arr[self.front_index]

    def size(self):
        return self.curr_size

    def empty(self):
        return self.curr_size == 0
