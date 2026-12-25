package algodat.tree;

public class HeapTree {
    private int[] heap = new int[10];
    private int size;
    private boolean min;

    public HeapTree(boolean min) {
        this.min = min;
    }

    boolean hp(int a, int b) {
        return min ? a < b : a > b;
    }

    public void insert(int v) {
        if (size == heap.length) {
            heap = java.util.Arrays.copyOf(heap, heap.length * 2);
        }
        int i = size++;
        heap[i] = v;
        while (i > 0) {
            int p = (i - 1) / 2;
            if (hp(heap[i], heap[p])) {
                int t = heap[i];
                heap[i] = heap[p];
                heap[p] = t;
                i = p;
            } else {
                break;
            }
        }
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[0];
    }

    public int extractRoot() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        int t = heap[0];
        heap[0] = heap[--size];
        if (size > 0) {
            sift(0);
        }
        return t;
    }

    public void buildHeap(int[] a) {
        heap = a.clone();
        size = a.length;
        for (int i = size / 2 - 1; i >= 0; i--) {
            sift(i);
        }
    }

    void sift(int i) {
        int b = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;
        if (l < size && hp(heap[l], heap[b])) {
            b = l;
        }
        if (r < size && hp(heap[r], heap[b])) {
            b = r;
        }
        if (b != i) {
            int t = heap[i];
            heap[i] = heap[b];
            heap[b] = t;
            sift(b);
        }
    }

    public void printHeap() {
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}
