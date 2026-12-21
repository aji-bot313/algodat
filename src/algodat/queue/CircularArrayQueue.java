package algodat.queue;

/**
 * Circular array-backed queue with dynamic resizing.
 */
public class CircularArrayQueue implements Queue {
    private int[] a;
    private int f = 0, r = 0, c = 0;

    public CircularArrayQueue() {
        this(4);
    }

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.a = new int[capacity];
    }

    @Override
    public void enqueue(int v) {
        if (c == a.length) {
            int[] b = new int[a.length * 2];
            for (int i = 0; i < c; i++) {
                b[i] = a[(f + i) % a.length];
            }
            a = b;
            f = 0;
            r = c;
        }
        a[r] = v;
        r = (r + 1) % a.length;
        c++;
    }

    @Override
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        int v = a[f];
        f = (f + 1) % a.length;
        c--;
        return v;
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return a[f];
    }

    @Override
    public boolean isEmpty() {
        return c == 0;
    }

    @Override
    public int size() {
        return c;
    }
}
