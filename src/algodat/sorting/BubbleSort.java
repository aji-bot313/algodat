package algodat.sorting;

import algodat.linkedlist.*;

public class BubbleSort {
    public static void sort(LinkedList l) {
        if (l.getHead() == null) {
            return;
        }
        boolean s;
        do {
            s = false;
            Node c = l.getHead();
            while (c.next != null) {
                if (c.data > c.next.data) {
                    int t = c.data;
                    c.data = c.next.data;
                    c.next.data = t;
                    s = true;
                }
                c = c.next;
            }
        } while (s);
    }
}
