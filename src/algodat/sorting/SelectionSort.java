package algodat.sorting;

import algodat.linkedlist.*;

public class SelectionSort {
    public static void sort(LinkedList l) {
        boolean circular = l instanceof CircularSinglyLinkedList;
        if (circular && l.getTail() != null) {
            l.getTail().next = null;
        }
        for (Node s = l.getHead(); s != null; s = s.next) {
            Node m = s;
            for (Node c = s.next; c != null; c = c.next) {
                if (c.data < m.data) {
                    m = c;
                }
            }
            int t = s.data;
            s.data = m.data;
            m.data = t;
        }
        if (circular && l.getTail() != null) {
            l.getTail().next = l.getHead();
        }
    }
}
