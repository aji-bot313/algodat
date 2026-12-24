package algodat.demo;

import algodat.linkedlist.*;

public class LinkedListDemo {
    public static void main(String[] a) {
        run();
    }

    public static void run() {
        System.out.println("\n===== LINKED LIST DEMO (by Aijiazi) =====");
        SinglyLinkedList s = new SinglyLinkedList();
        s.insert(10);
        s.insert(20);
        s.insert(30);
        s.printList();

        CircularDoublyLinkedList c = new CircularDoublyLinkedList();
        c.insert(1);
        c.insert(2);
        c.printList();

        System.out.println(new Student(101, "Aijiazi", 3.75));
    }
}
