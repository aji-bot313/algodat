package algodat.linkedlist;

/**
 * Singly linked list implementation of {@link LinkedList}.
 */
public class SinglyLinkedList extends LinkedList {

    @Override
    public void insert(int v) {
        Node n = new Node(v);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        length++;
    }

    @Override
    public boolean remove(int v) {
        if (head == null) {
            return false;
        }
        if (head.data == v) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            length--;
            return true;
        }
        Node c = head;
        while (c.next != null) {
            if (c.next.data == v) {
                if (c.next == tail) {
                    tail = c;
                }
                c.next = c.next.next;
                length--;
                return true;
            }
            c = c.next;
        }
        return false;
    }

    @Override
    public int get(int i) {
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException("Index " + i + " out of bounds for length " + length);
        }
        Node c = head;
        for (int k = 0; k < i; k++) {
            c = c.next;
        }
        return c.data;
    }

    @Override
    public boolean set(int i, int v) {
        if (i < 0 || i >= length) {
            return false;
        }
        Node c = head;
        for (int k = 0; k < i; k++) {
            c = c.next;
        }
        c.data = v;
        return true;
    }

    @Override
    public void printList() {
        Node c = head;
        while (c != null) {
            System.out.print(c.data + " ");
            c = c.next;
        }
        System.out.println();
    }
}
