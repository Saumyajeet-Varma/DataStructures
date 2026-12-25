class ListNode:
    def __init__(self, val=0, next_node=None):
        self.val = val
        self.next = next_node


class InsertNode:
    def insert_head(self, head, val):
        return ListNode(val, head)

    def insert_tail(self, head, val):
        node = ListNode(val)
        if head is None:
            return node
        curr = head
        while curr.next:
            curr = curr.next
        curr.next = node
        return head

    # k is 1-based. Invalid positions leave the list unchanged.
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
        curr.next = ListNode(val, curr.next)
        return head

    def insert_after_node(self, node, val):
        if node is not None:
            node.next = ListNode(val, node.next)


class DeleteNode:
    def delete_head(self, head):
        return None if head is None else head.next

    def delete_tail(self, head):
        if head is None or head.next is None:
            return None
        curr = head
        while curr.next.next:
            curr = curr.next
        curr.next = None
        return head

    def delete_at_kth_position(self, head, k):
        if k <= 0 or head is None:
            return head
        if k == 1:
            return head.next
        curr = head
        for _ in range(1, k - 1):
            if curr is None:
                return head
            curr = curr.next
        if curr is not None and curr.next is not None:
            curr.next = curr.next.next
        return head

    def delete_after_node(self, node):
        if node is not None and node.next is not None:
            node.next = node.next.next


class Operations:
    def print_ll(self, head):
        curr = head
        while curr:
            print(curr.val, end="\t")
            curr = curr.next
        print()

    def convert_array_to_list(self, arr):
        dummy = ListNode()
        tail = dummy
        for value in arr:
            tail.next = ListNode(value)
            tail = tail.next
        return dummy.next

    def length_of_ll(self, head):
        length, curr = 0, head
        while curr:
            length += 1
            curr = curr.next
        return length
