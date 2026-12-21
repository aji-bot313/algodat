package algodat.queue;
import algodat.linkedlist.SinglyLinkedList;
public class LinkedQueue implements Queue {
    private SinglyLinkedList l=new SinglyLinkedList();
    public void enqueue(int v){l.insert(v);}
    public int dequeue(){int v=l.get(0);l.remove(v);return v;}
    public int peek(){return l.get(0);}
    public boolean isEmpty(){return l.isEmpty();}
    public int size(){return l.getLength();}
}

