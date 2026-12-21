package algodat.linkedlist;

/**
 * Circular singly linked list maintaining {@code tail.next == head} in all operations.
 */
public class CircularSinglyLinkedList extends SinglyLinkedList {

    @Override
    public void insert(int v) {
        Node n = new Node(v);
        if (head == null) {
            head = tail = n;
            tail.next = head;
        } else {
            tail.next = n;
            tail = n;
            tail.next = head;
        }
        length++;
    }

    @Override
    public boolean remove(int v) {
        if (head == null) {
            return false;
        }
        if (head == tail) {
            if (head.data == v) {
                head = tail = null;
                length--;
                return true;
            }
            return false;
        }
        if (head.data == v) {
            head = head.next;
            tail.next = head;
            length--;
            return true;
        }
        Node c = head;
        do {
            if (c.next.data == v) {
                if (c.next == tail) {
                    tail = c;
                }
                c.next = c.next.next;
                tail.next = head;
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
        Node c = head;
        do {
            System.out.print(c.data + " ");
            c = c.next;
        } while (c != head);
        System.out.println();
    }
}
