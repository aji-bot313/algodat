package algodat.sorting;

import algodat.linkedlist.*;

public class QuickSort {
    public static void sort(LinkedList l) {
        boolean circular = l instanceof CircularSinglyLinkedList;
        if (circular && l.getTail() != null) {
            l.getTail().next = null;
        }
        Node head = qs(l.getHead());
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

    static Node qs(Node h) {
        if (h == null || h.next == null) {
            return h;
        }
        int p = h.data;
        Node lh = null, lt = null, eh = null, et = null, gh = null, gt = null, c = h;
        while (c != null) {
            Node n = c.next;
            c.next = null;
            if (c.data < p) {
                if (lh == null) {
                    lh = lt = c;
                } else {
                    lt.next = c;
                    lt = c;
                }
            } else if (c.data > p) {
                if (gh == null) {
                    gh = gt = c;
                } else {
                    gt.next = c;
                    gt = c;
                }
            } else {
                if (eh == null) {
                    eh = et = c;
                } else {
                    et.next = c;
                    et = c;
                }
            }
            c = n;
        }
        lh = qs(lh);
        gh = qs(gh);
        Node d = new Node(0), t = d;
        for (Node x : new Node[] { lh, eh, gh }) {
            if (x != null) {
                t.next = x;
                while (t.next != null) {
                    t = t.next;
                }
            }
        }
        return d.next;
    }
}
