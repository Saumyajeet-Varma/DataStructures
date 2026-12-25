class DLLNode:
    def __init__(self, val=0):
        self.val = val
        self.prev = None
        self.next = None


class InsertNode:
    def insert_head(self, head, val):
        node = DLLNode(val)
        node.next = head
        if head:
            head.prev = node
        return node

    def insert_tail(self, head, val):
        node = DLLNode(val)
        if head is None:
            return node
        curr = head
        while curr.next:
            curr = curr.next
        curr.next = node
        node.prev = curr
        return head

    def insert_at_kth_position(self, head, val, k):
        if k <= 0:
            return head
        if k == 1:
            return self.insert_head(head, val)
        curr = head
        for _ in range(1, k - 1):
            if curr is None:
                return head
            curr = curr.next
        if curr is None:
            return head
        node, nxt = DLLNode(val), curr.next
        node.prev, node.next = curr, nxt
        curr.next = node
        if nxt:
            nxt.prev = node
        return head

    def insert_after_node(self, node, val):
        if node is None:
            return
        nxt, added = node.next, DLLNode(val)
        added.prev, added.next = node, nxt
        node.next = added
        if nxt:
            nxt.prev = added

    def insert_before_node(self, node, val):
        if node is None:
            return
        prev, added = node.prev, DLLNode(val)
        added.prev, added.next = prev, node
        node.prev = added
        if prev:
            prev.next = added


class DeleteNode:
    def delete_head(self, head):
        if head is None:
            return None
        nxt = head.next
        if nxt:
            nxt.prev = None
        head.next = None
        return nxt

    def delete_tail(self, head):
        if head is None or head.next is None:
            return None
        curr = head
        while curr.next:
            curr = curr.next
        curr.prev.next = None
        curr.prev = None
        return head

    def delete_at_kth_position(self, head, k):
        if k <= 0 or head is None:
            return head
        if k == 1:
            return self.delete_head(head)
        curr = head
        for _ in range(1, k):
            if curr is None:
                return head
            curr = curr.next
        if curr is None:
            return head
        if curr.prev:
            curr.prev.next = curr.next
        if curr.next:
            curr.next.prev = curr.prev
        curr.prev = curr.next = None
        return head

    def delete_after_node(self, node):
        if node is None or node.next is None:
            return
        deleted = node.next
        node.next = deleted.next
        if deleted.next:
            deleted.next.prev = node
        deleted.prev = deleted.next = None

    def delete_before_node(self, node):
        if node is None or node.prev is None:
            return
        deleted = node.prev
        node.prev = deleted.prev
        if deleted.prev:
            deleted.prev.next = node
        deleted.prev = deleted.next = None


class Operations:
    def print_dll(self, head):
        curr = head
        while curr:
            print(curr.val, end="\t")
            curr = curr.next
        print()

    def convert_array_to_list(self, arr):
        dummy, tail = DLLNode(), None
        tail = dummy
        for value in arr:
            node = DLLNode(value)
            tail.next = node
            node.prev = tail
            tail = node
        head = dummy.next
        if head:
            head.prev = None
        return head

    def length_of_dll(self, head):
        length, curr = 0, head
        while curr:
            length += 1
            curr = curr.next
        return length
