package algodat.linkedlist;

/**
 * Doubly linked list with O(1) head/tail operations and O(n/2) bidirectional indexing.
 */
public class DoublyLinkedList {
    protected DoubleNode head, tail;
    protected int length;

    public DoubleNode getHead() {
        return head;
    }

    public DoubleNode getTail() {
        return tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void insert(int v) {
        DoubleNode n = new DoubleNode(v);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        length++;
    }

    public boolean remove(int v) {
        DoubleNode c = head;
        while (c != null) {
            if (c.data == v) {
                if (c.prev != null) {
                    c.prev.next = c.next;
                } else {
                    head = c.next;
                }
                if (c.next != null) {
                    c.next.prev = c.prev;
                } else {
                    tail = c.prev;
                }
                length--;
                return true;
            }
            c = c.next;
        }
        return false;
    }

    protected DoubleNode nodeAt(int i) {
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException("Index " + i + " out of bounds for length " + length);
        }
        DoubleNode c;
        if (i < length / 2) {
            c = head;
            for (int k = 0; k < i; k++) {
                c = c.next;
            }
        } else {
            c = tail;
            for (int k = length - 1; k > i; k--) {
                c = c.prev;
            }
        }
        return c;
    }

    public int get(int i) {
        return nodeAt(i).data;
    }

    public boolean set(int i, int v) {
        if (i < 0 || i >= length) {
            return false;
        }
        nodeAt(i).data = v;
        return true;
    }

    public void printList() {
        DoubleNode c = head;
        while (c != null) {
            System.out.print(c.data + " ");
            c = c.next;
        }
        System.out.println();
    }

    public void printReverse() {
        DoubleNode c = tail;
        while (c != null) {
            System.out.print(c.data + " ");
            c = c.prev;
        }
        System.out.println();
    }
}
