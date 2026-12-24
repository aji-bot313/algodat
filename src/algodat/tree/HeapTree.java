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
        heap[size++] = v;
        for (int i = size / 2 - 1; i >= 0; i--) {
            sift(i);
        }
    }

    public int peek() {
        return heap[0];
    }

    public int extractRoot() {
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
