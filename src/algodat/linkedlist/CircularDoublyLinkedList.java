package algodat.linkedlist;

/**
 * Circular doubly linked list maintaining {@code tail.next == head} and {@code head.prev == tail}.
 */
public class CircularDoublyLinkedList extends DoublyLinkedList {

    @Override
    public void insert(int v) {
        DoubleNode n = new DoubleNode(v);
        if (head == null) {
            head = tail = n;
            tail.next = head;
            head.prev = tail;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
            tail.next = head;
            head.prev = tail;
        }
        length++;
    }

    @Override
    public boolean remove(int v) {
        if (head == null) {
            return false;
        }
        DoubleNode c = head;
        do {
            if (c.data == v) {
                if (length == 1) {
                    head = tail = null;
                } else {
                    c.prev.next = c.next;
                    c.next.prev = c.prev;
                    if (c == head) {
                        head = c.next;
                    }
                    if (c == tail) {
                        tail = c.prev;
                    }
                    tail.next = head;
                    head.prev = tail;
                }
                length--;
                return true;
            }
            c = c.next;
        } while (c != head);
        return false;
    }

    @Override
    public void printList() {
        if (head == null) {
            System.out.println();
            return;
        }
        DoubleNode c = head;
        do {
            System.out.print(c.data + " ");
            c = c.next;
        } while (c != head);
        System.out.println();
    }

    @Override
    public void printReverse() {
        if (tail == null) {
            System.out.println();
            return;
        }
        DoubleNode c = tail;
        do {
            System.out.print(c.data + " ");
            c = c.prev;
        } while (c != tail);
        System.out.println();
    }
}
