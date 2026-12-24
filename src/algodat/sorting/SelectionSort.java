package algodat.sorting;

import algodat.linkedlist.*;

public class SelectionSort {
    public static void sort(LinkedList l) {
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
    }
}
