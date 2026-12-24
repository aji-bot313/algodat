package algodat.stack;

import algodat.linkedlist.SinglyLinkedList;

public class LinkedStack implements Stack {
    private SinglyLinkedList l = new SinglyLinkedList();

    @Override
    public void push(int v) {
        l.insert(v);
    }

    @Override
    public int pop() {
        int v = l.get(l.getLength() - 1);
        l.remove(v);
        return v;
    }

    @Override
    public int peek() {
        return l.get(l.getLength() - 1);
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
