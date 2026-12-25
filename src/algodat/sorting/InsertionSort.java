package algodat.sorting;

import algodat.linkedlist.*;

public class InsertionSort {
    public static void sort(LinkedList l) {
        Node s = null;
        Node c = l.getHead();
        while (c != null) {
            Node n = c.next;
            if (s == null || c.data < s.data) {
                c.next = s;
                s = c;
            } else {
                Node p = s;
                while (p.next != null && p.next.data < c.data) {
                    p = p.next;
                }
                c.next = p.next;
                p.next = c;
            }
            c = n;
        }
        l.setHead(s);
        Node t = s;
        while (t != null && t.next != null) {
            t = t.next;
        }
        l.setTail(t);
    }
}
