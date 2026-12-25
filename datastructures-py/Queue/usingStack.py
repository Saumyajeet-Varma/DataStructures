class QueueUsingTwoStacksPushCostly:
    def __init__(self):
        self.stack1, self.stack2 = [], []

    def push(self, val):
        while self.stack1:
            self.stack2.append(self.stack1.pop())
        self.stack1.append(val)
        while self.stack2:
            self.stack1.append(self.stack2.pop())

    def pop(self):
        if not self.stack1:
            raise IndexError("Queue underflow")
        return self.stack1.pop()

    def front(self):
        if not self.stack1:
            raise IndexError("Queue is empty")
        return self.stack1[-1]

    def size(self):
        return len(self.stack1)

    def empty(self):
        return not self.stack1


class QueueUsingTwoStacksPopCostly:
    def __init__(self):
        self.input_stack, self.output_stack = [], []

    def push(self, val):
        self.input_stack.append(val)

    def _transfer(self):
        if not self.output_stack:
            while self.input_stack:
                self.output_stack.append(self.input_stack.pop())

    def pop(self):
        self._transfer()
        if not self.output_stack:
            raise IndexError("Queue underflow")
        return self.output_stack.pop()

    def front(self):
        self._transfer()
        if not self.output_stack:
            raise IndexError("Queue is empty")
        return self.output_stack[-1]

    def size(self):
        return len(self.input_stack) + len(self.output_stack)

    def empty(self):
        return not self.input_stack and not self.output_stack
