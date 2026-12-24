package algodat.queue;

import algodat.linkedlist.SinglyLinkedList;

public class LinkedQueue implements Queue {
    private SinglyLinkedList l = new SinglyLinkedList();

    @Override
    public void enqueue(int v) {
        l.insert(v);
    }

    @Override
    public int dequeue() {
        int v = l.get(0);
        l.remove(v);
        return v;
    }

    @Override
    public int peek() {
        return l.get(0);
    }

    @Override
    public boolean isEmpty() {
        return l.isEmpty();
    }

    @Override
    public int size() {
        return l.getLength();
    }
}
