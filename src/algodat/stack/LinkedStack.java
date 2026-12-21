package algodat.stack;
import algodat.linkedlist.SinglyLinkedList;
public class LinkedStack implements Stack {
    private SinglyLinkedList l=new SinglyLinkedList();
    public void push(int v){l.insert(v);}
    public int pop(){int v=l.get(l.getLength()-1);l.remove(v);return v;}
    public int peek(){return l.get(l.getLength()-1);}
    public boolean isEmpty(){return l.isEmpty();}
    public int size(){return l.getLength();}
}

