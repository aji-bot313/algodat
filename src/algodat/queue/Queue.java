package algodat.queue;

public interface Queue {
    void enqueue(int v);

    int dequeue();

    int peek();

    boolean isEmpty();

    int size();
}
