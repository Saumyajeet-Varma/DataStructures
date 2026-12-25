class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class InsertNode {
    public ListNode insertHead(ListNode head, int val) { return new ListNode(val, head); }

    public ListNode insertTail(ListNode head, int val) {
        ListNode node = new ListNode(val);
        if (head == null) return node;
        ListNode curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = node;
        return head;
    }

    // k is 1-based; invalid positions leave the list unchanged.
    public ListNode insertAtKthPosition(ListNode head, int val, int k) {
        if (k <= 0) return head;
        if (k == 1) return insertHead(head, val);
        ListNode curr = head;
        for (int i = 1; curr != null && i < k - 1; i++) curr = curr.next;
        if (curr == null) return head;
        curr.next = new ListNode(val, curr.next);
        return head;
    }

    public void insertAfterNode(ListNode node, int val) {
        if (node != null) node.next = new ListNode(val, node.next);
    }
}

class DeleteNode {
    public ListNode deleteHead(ListNode head) { return head == null ? null : head.next; }

    public ListNode deleteTail(ListNode head) {
        if (head == null || head.next == null) return null;
        ListNode curr = head;
        while (curr.next.next != null) curr = curr.next;
        curr.next = null;
        return head;
    }

    public ListNode deleteAtKthPosition(ListNode head, int k) {
        if (k <= 0 || head == null) return head;
        if (k == 1) return head.next;
        ListNode curr = head;
        for (int i = 1; curr != null && i < k - 1; i++) curr = curr.next;
        if (curr != null && curr.next != null) curr.next = curr.next.next;
        return head;
    }

    public void deleteAfterNode(ListNode node) {
        if (node != null && node.next != null) node.next = node.next.next;
    }
}

class Operations {
    public void printLL(ListNode head) {
        for (ListNode curr = head; curr != null; curr = curr.next)
            System.out.print(curr.val + "\\t");
        System.out.println();
    }

    public ListNode convertArrayToList(int[] arr) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int value : arr) { tail.next = new ListNode(value); tail = tail.next; }
        return dummy.next;
    }

    public int lengthOfLL(ListNode head) {
        int length = 0;
        for (ListNode curr = head; curr != null; curr = curr.next) length++;
        return length;
    }
}
