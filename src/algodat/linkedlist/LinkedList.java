package algodat.linkedlist;

public abstract class LinkedList {
    protected Node head;
    protected Node tail;
    protected int length;

    public Node getHead() {
        return head;
    }

    public Node getTail() {
        return tail;
    }

    public void setHead(Node h) {
        this.head = h;
    }

    public void setTail(Node t) {
        this.tail = t;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public abstract void insert(int v);

    public abstract boolean remove(int v);

    public abstract int get(int i);

    public abstract boolean set(int i, int v);

    public abstract void printList();
}
