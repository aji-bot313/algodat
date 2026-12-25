package algodat.queue;

public class PriorityQueue {
    private PriorityNode h;
    private int s;

    public void insert(int d, int p) {
        PriorityNode n = new PriorityNode(d, p);
        if (h == null || p > h.priority) {
            n.next = h;
            h = n;
        } else {
            PriorityNode c = h;
            while (c.next != null && c.next.priority >= p) {
                c = c.next;
            }
            n.next = c.next;
            c.next = n;
        }
        s++;
    }

    public int peek() {
        if (h == null) {
            throw new IllegalStateException("PriorityQueue is empty");
        }
        return h.data;
    }

    public int pop() {
        if (h == null) {
            throw new IllegalStateException("PriorityQueue is empty");
        }
        int v = h.data;
        h = h.next;
        s--;
        return v;
    }

    public boolean isEmpty() {
        return s == 0;
    }

    public int size() {
        return s;
    }
}
