package algodat.sorting;

import algodat.linkedlist.*;

public class MergeSort {
    public static void sort(LinkedList l) {
        boolean circular = l instanceof CircularSinglyLinkedList;
        if (circular && l.getTail() != null) {
            l.getTail().next = null;
        }
        Node head = ms(l.getHead());
        l.setHead(head);
        Node t = head;
        while (t != null && t.next != null) {
            t = t.next;
        }
        l.setTail(t);
        if (circular && t != null) {
            t.next = head;
        }
    }

    static Node ms(Node h) {
        if (h == null || h.next == null) {
            return h;
        }
        Node s = h, f = h.next;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }
        Node r = s.next;
        s.next = null;
        return mg(ms(h), ms(r));
    }

    static Node mg(Node a, Node b) {
        Node d = new Node(0), t = d;
        while (a != null && b != null) {
            if (a.data <= b.data) {
                t.next = a;
                a = a.next;
            } else {
                t.next = b;
                b = b.next;
            }
            t = t.next;
        }
        t.next = a != null ? a : b;
        return d.next;
    }
}
