package algodat.demo;

import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.*;

public class SortingDemo {
    public static void main(String[] a) {
        run();
    }

    public static void run() {
        System.out.println("\n===== SORTING DEMO (by Aijiazi) =====");
        SinglyLinkedList l = new SinglyLinkedList();
        l.insert(42);
        l.insert(17);
        l.insert(93);
        l.insert(8);
        BubbleSort.sort(l);
        l.printList();
    }
}
