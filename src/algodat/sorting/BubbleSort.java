package algodat.sorting;

import algodat.linkedlist.*;

public class BubbleSort {
    public static void sort(LinkedList l) {
        int n = l.getLength();
        if (l.getHead() == null || n <= 1) {
            return;
        }
        boolean s;
        do {
            s = false;
            Node c = l.getHead();
            for (int i = 0; i < n - 1 && c.next != null; i++) {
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
