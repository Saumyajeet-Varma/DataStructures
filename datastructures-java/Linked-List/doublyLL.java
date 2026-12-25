class DLLNode {
    int val;
    DLLNode prev, next;
    DLLNode(int val) { this.val = val; }
}

class InsertNode {
    public DLLNode insertHead(DLLNode head, int val) {
        DLLNode node = new DLLNode(val);
        node.next = head;
        if (head != null) head.prev = node;
        return node;
    }

    public DLLNode insertTail(DLLNode head, int val) {
        DLLNode node = new DLLNode(val);
        if (head == null) return node;
        DLLNode curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = node; node.prev = curr;
        return head;
    }

    public DLLNode insertAtKthPosition(DLLNode head, int val, int k) {
        if (k <= 0) return head;
        if (k == 1) return insertHead(head, val);
        DLLNode curr = head;
        for (int i = 1; curr != null && i < k - 1; i++) curr = curr.next;
        if (curr == null) return head;
        DLLNode node = new DLLNode(val), next = curr.next;
        node.prev = curr; node.next = next; curr.next = node;
        if (next != null) next.prev = node;
        return head;
    }

    public void insertAfterNode(DLLNode node, int val) {
        if (node == null) return;
        DLLNode next = node.next, added = new DLLNode(val);
        added.prev = node; added.next = next; node.next = added;
        if (next != null) next.prev = added;
    }

    public void insertBeforeNode(DLLNode node, int val) {
        if (node == null) return;
        DLLNode added = new DLLNode(val), prev = node.prev;
        added.next = node; added.prev = prev; node.prev = added;
        if (prev != null) prev.next = added;
    }
}

class DeleteNode {
    public DLLNode deleteHead(DLLNode head) {
        if (head == null) return null;
        DLLNode next = head.next;
        if (next != null) next.prev = null;
        head.next = null;
        return next;
    }

    public DLLNode deleteTail(DLLNode head) {
        if (head == null) return null;
        if (head.next == null) return null;
        DLLNode curr = head;
        while (curr.next != null) curr = curr.next;
        curr.prev.next = null; curr.prev = null;
        return head;
    }

    public DLLNode deleteAtKthPosition(DLLNode head, int k) {
        if (k <= 0 || head == null) return head;
        if (k == 1) return deleteHead(head);
        DLLNode curr = head;
        for (int i = 1; curr != null && i < k; i++) curr = curr.next;
        if (curr == null) return head;
        if (curr.prev != null) curr.prev.next = curr.next;
        if (curr.next != null) curr.next.prev = curr.prev;
        curr.prev = curr.next = null;
        return head;
    }

    public void deleteAfterNode(DLLNode node) {
        if (node == null || node.next == null) return;
        DLLNode del = node.next; node.next = del.next;
        if (del.next != null) del.next.prev = node;
        del.prev = del.next = null;
    }

    public void deleteBeforeNode(DLLNode node) {
        if (node == null || node.prev == null) return;
        DLLNode del = node.prev; node.prev = del.prev;
        if (del.prev != null) del.prev.next = node;
        del.prev = del.next = null;
    }
}

class Operations {
    public void printDLL(DLLNode head) {
        for (DLLNode curr = head; curr != null; curr = curr.next)
            System.out.print(curr.val + "\\t");
        System.out.println();
    }

    public DLLNode convertArrayToList(int[] arr) {
        DLLNode dummy = new DLLNode(0), tail = dummy;
        for (int value : arr) {
            DLLNode node = new DLLNode(value);
            tail.next = node; node.prev = tail; tail = node;
        }
        DLLNode head = dummy.next;
        if (head != null) head.prev = null;
        return head;
    }

    public int lengthOfDLL(DLLNode head) {
        int length = 0;
        for (DLLNode curr = head; curr != null; curr = curr.next) length++;
        return length;
    }
}
