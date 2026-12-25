package algodat.stack;

import algodat.linkedlist.Node;

public class LinkedStack implements Stack {
    private Node top;
    private int count;

    @Override
    public void push(int v) {
        Node n = new Node(v);
        n.next = top;
        top = n;
        count++;
    }

    @Override
    public int pop() {
        if (top == null) {
            throw new IndexOutOfBoundsException("Stack is empty");
        }
        int v = top.data;
        top = top.next;
        count--;
        return v;
    }

    @Override
    public int peek() {
        if (top == null) {
            throw new IndexOutOfBoundsException("Stack is empty");
        }
        return top.data;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }
}
