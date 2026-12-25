package algodat.test;

import algodat.graph.*;
import algodat.linkedlist.*;
import algodat.queue.*;
import algodat.sorting.*;
import algodat.stack.*;
import algodat.tree.*;

public class AlgodatTest {

    private static void assertEqual(Object expected, Object actual, String label) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new RuntimeException("FAILED [" + label + "] expected: " + expected + ", actual: " + actual);
        }
    }

    private static void testLinkedList() {
        SinglyLinkedList s = new SinglyLinkedList();
        assertEqual(true, s.isEmpty(), "SinglyLinkedList initial empty");
        s.insert(10);
        s.insert(20);
        s.insert(30);
        assertEqual(3, s.getLength(), "SinglyLinkedList length");
        assertEqual(10, s.get(0), "SinglyLinkedList get(0)");
        assertEqual(30, s.get(2), "SinglyLinkedList get(2)");
        assertEqual(true, s.set(1, 25), "SinglyLinkedList set(1)");
        assertEqual(25, s.get(1), "SinglyLinkedList get(1)");
        assertEqual(true, s.remove(10), "SinglyLinkedList remove head");
        assertEqual(true, s.remove(30), "SinglyLinkedList remove tail");
        assertEqual(true, s.remove(25), "SinglyLinkedList remove last");
        assertEqual(true, s.isEmpty(), "SinglyLinkedList empty");
        assertEqual(false, s.remove(99), "SinglyLinkedList remove missing");
        System.out.println("PASS: SinglyLinkedList");

        CircularSinglyLinkedList cs = new CircularSinglyLinkedList();
        cs.insert(1);
        cs.insert(2);
        assertEqual(true, cs.getTail().next == cs.getHead(), "CircularSinglyLinkedList invariant");
        assertEqual(true, cs.remove(1), "CircularSinglyLinkedList remove");
        assertEqual(true, cs.getTail().next == cs.getHead(), "CircularSinglyLinkedList invariant after remove");
        System.out.println("PASS: CircularSinglyLinkedList");

        DoublyLinkedList d = new DoublyLinkedList();
        d.insert(10);
        d.insert(20);
        d.insert(30);
        assertEqual(10, d.get(0), "DoublyLinkedList get(0)");
        assertEqual(30, d.get(2), "DoublyLinkedList get(2)");
        assertEqual(true, d.set(1, 25), "DoublyLinkedList set(1)");
        assertEqual(25, d.get(1), "DoublyLinkedList get(1)");
        assertEqual(true, d.remove(25), "DoublyLinkedList remove");
        assertEqual(2, d.getLength(), "DoublyLinkedList length");
        System.out.println("PASS: DoublyLinkedList");

        CircularDoublyLinkedList cd = new CircularDoublyLinkedList();
        cd.insert(1);
        cd.insert(2);
        assertEqual(true, cd.getTail().next == cd.getHead(), "CircularDoublyLinkedList tail.next == head");
        assertEqual(true, cd.getHead().prev == cd.getTail(), "CircularDoublyLinkedList head.prev == tail");
        assertEqual(true, cd.remove(1), "CircularDoublyLinkedList remove");
        assertEqual(true, cd.getTail().next == cd.getHead(), "CircularDoublyLinkedList invariant after remove");
        System.out.println("PASS: CircularDoublyLinkedList");
    }

    private static void testStackAndQueue() {
        LinkedStack stack = new LinkedStack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertEqual(3, stack.size(), "Stack size");
        assertEqual(30, stack.peek(), "Stack peek");
        assertEqual(30, stack.pop(), "Stack pop 1");
        assertEqual(20, stack.pop(), "Stack pop 2");
        assertEqual(10, stack.pop(), "Stack pop 3");
        assertEqual(true, stack.isEmpty(), "Stack empty");
        assertEqual("ABCD-*+", InfixToPostfix.convert("A+B*(C-D)"), "InfixToPostfix");
        System.out.println("PASS: Stack & InfixToPostfix");

        LinkedQueue lq = new LinkedQueue();
        lq.enqueue(1);
        lq.enqueue(2);
        assertEqual(1, lq.dequeue(), "LinkedQueue dequeue");
        assertEqual(2, lq.peek(), "LinkedQueue peek");

        DoublyLinkedQueue dq = new DoublyLinkedQueue();
        dq.enqueue(10);
        dq.enqueue(20);
        assertEqual(10, dq.dequeue(), "DoublyLinkedQueue dequeue");

        CircularArrayQueue cq = new CircularArrayQueue(2);
        cq.enqueue(100);
        cq.enqueue(200);
        cq.enqueue(300);
        assertEqual(3, cq.size(), "CircularArrayQueue resize");
        assertEqual(100, cq.dequeue(), "CircularArrayQueue dequeue");

        PriorityQueue pq = new PriorityQueue();
        pq.insert(5, 2);
        pq.insert(10, 5);
        pq.insert(7, 8);
        assertEqual(7, pq.peek(), "PriorityQueue peek");
        assertEqual(7, pq.pop(), "PriorityQueue pop 1");
        assertEqual(10, pq.pop(), "PriorityQueue pop 2");
        assertEqual(5, pq.pop(), "PriorityQueue pop 3");
        assertEqual(true, pq.isEmpty(), "PriorityQueue empty");
        System.out.println("PASS: Queue & PriorityQueue");
    }

    private static void testTrees() {
        BinarySearchTree bst = new BinarySearchTree();
        int[] values = { 50, 30, 70, 20, 40, 60, 80 };
        for (int v : values) {
            bst.insert(v);
        }
        assertEqual(true, bst.search(40), "BST search 40");
        assertEqual(false, bst.search(99), "BST search 99");
        assertEqual(20, bst.findMin(), "BST min");
        assertEqual(80, bst.findMax(), "BST max");

        bst.delete(20);
        assertEqual(false, bst.search(20), "BST delete leaf");
        bst.delete(30);
        assertEqual(false, bst.search(30), "BST delete 1-child");
        bst.delete(50);
        assertEqual(false, bst.search(50), "BST delete 2-children");
        assertEqual(true, bst.search(40), "BST still contains 40");
        System.out.println("PASS: BinarySearchTree");

        HeapTree minHeap = new HeapTree(true);
        minHeap.buildHeap(new int[] { 9, 4, 7, 1 });
        assertEqual(1, minHeap.peek(), "MinHeap peek");
        assertEqual(1, minHeap.extractRoot(), "MinHeap extract 1");
        assertEqual(4, minHeap.extractRoot(), "MinHeap extract 2");

        HeapTree maxHeap = new HeapTree(false);
        maxHeap.buildHeap(new int[] { 9, 4, 7, 1 });
        assertEqual(9, maxHeap.peek(), "MaxHeap peek");
        assertEqual(9, maxHeap.extractRoot(), "MaxHeap extract 1");
        System.out.println("PASS: HeapTree");
    }

    private static void testGraph() {
        Graph g = new Graph(5, false, true);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(0, 3, 6);

        assertEqual(11, MST.totalWeight(MST.kruskal(g)), "MST Kruskal totalWeight");
        assertEqual(11, MST.totalWeight(MST.prim(g)), "MST Prim totalWeight");

        int[] prev = new int[5];
        int[] dist = Dijkstra.shortestPaths(g, 0, prev);
        assertEqual(0, dist[0], "Dijkstra dist[0]");
        assertEqual(2, dist[1], "Dijkstra dist[1]");
        assertEqual(5, dist[2], "Dijkstra dist[2]");
        assertEqual(6, dist[3], "Dijkstra dist[3]");
        assertEqual(Integer.MAX_VALUE, dist[4], "Dijkstra dist[4] unreachable");

        Graph dg = new Graph(3, true, false);
        dg.addEdge(0, 1);
        dg.addEdge(1, 2);
        assertEqual(false, CycleDetection.hasCycleDirected(dg), "Directed acyclic");
        dg.addEdge(2, 0);
        assertEqual(true, CycleDetection.hasCycleDirected(dg), "Directed cycle");
        System.out.println("PASS: Graph (MST, Dijkstra, CycleDetection)");
    }

    private static void verifySorted(SinglyLinkedList list, String name) {
        Node c = list.getHead();
        while (c != null && c.next != null) {
            if (c.data > c.next.data) {
                throw new RuntimeException("FAILED [" + name + "] not sorted");
            }
            c = c.next;
        }
    }

    private static void testSorting() {
        int[] sample = { 42, 7, 19, 3, 88, 19, 1, 55, 12 };
        String[] names = { "BubbleSort", "SelectionSort", "InsertionSort", "MergeSort", "QuickSort" };

        for (int algo = 0; algo < 5; algo++) {
            SinglyLinkedList list = new SinglyLinkedList();
            for (int v : sample) {
                list.insert(v);
            }
            if (algo == 0) {
                BubbleSort.sort(list);
            } else if (algo == 1) {
                SelectionSort.sort(list);
            } else if (algo == 2) {
                InsertionSort.sort(list);
            } else if (algo == 3) {
                MergeSort.sort(list);
            } else {
                QuickSort.sort(list);
            }
            verifySorted(list, names[algo]);
        }
        System.out.println("PASS: Sorting (Bubble, Selection, Insertion, Merge, Quick)");
    }

    private static SinglyLinkedList makeReversedList(int n) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = n; i > 0; i--) {
            list.insert(i);
        }
        return list;
    }

    private static void runBenchmark() {
        int n = 1000;
        SinglyLinkedList b1 = makeReversedList(n);
        SinglyLinkedList b2 = makeReversedList(n);
        SinglyLinkedList b3 = makeReversedList(n);
        SinglyLinkedList b4 = makeReversedList(n);
        SinglyLinkedList b5 = makeReversedList(n);

        long t1 = System.nanoTime();
        BubbleSort.sort(b1);
        long bubbleTime = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        SelectionSort.sort(b2);
        long selectionTime = System.nanoTime() - t2;

        long t3 = System.nanoTime();
        InsertionSort.sort(b3);
        long insertionTime = System.nanoTime() - t3;

        long t4 = System.nanoTime();
        MergeSort.sort(b4);
        long mergeTime = System.nanoTime() - t4;

        long t5 = System.nanoTime();
        QuickSort.sort(b5);
        long quickTime = System.nanoTime() - t5;

        System.out.println("--- Benchmark (N=" + n + ", worst-case reversed) ---");
        System.out.println("BubbleSort    : " + (bubbleTime / 1000) + " us");
        System.out.println("SelectionSort : " + (selectionTime / 1000) + " us");
        System.out.println("InsertionSort : " + (insertionTime / 1000) + " us");
        System.out.println("MergeSort     : " + (mergeTime / 1000) + " us");
        System.out.println("QuickSort     : " + (quickTime / 1000) + " us");
    }

    private static void testEdgeCases() {
        LinkedStack st = new LinkedStack();
        st.push(1);
        st.push(2);
        st.push(1);
        assertEqual(1, st.pop(), "Stack dup pop 1");
        assertEqual(2, st.pop(), "Stack dup pop 2");
        assertEqual(1, st.pop(), "Stack dup pop 3");
        assertEqual("abc*d+*", InfixToPostfix.convert("a*(b*c+d)"), "Infix a*(b*c+d)");
        assertEqual("abc*d+*", InfixToPostfix.convert("a * ( b * c + d )"), "Infix spaces");

        BinaryTree bt = new BinaryTree();
        bt.insert(1);
        bt.insert(2);
        bt.insert(3);
        bt.insert(4);
        assertEqual(1, bt.root.data, "BinaryTree root");
        assertEqual(2, bt.root.left.data, "BinaryTree left");
        assertEqual(3, bt.root.right.data, "BinaryTree right");
        assertEqual(4, bt.root.left.left.data, "BinaryTree left.left");

        SinglyLinkedList sl = new SinglyLinkedList();
        sl.insert(3);
        sl.insert(1);
        sl.insert(2);
        MergeSort.sort(sl);
        sl.insert(9);
        assertEqual(4, sl.getLength(), "MergeSort+insert len");
        assertEqual(3, sl.get(2), "MergeSort+insert [2]");
        assertEqual(9, sl.get(3), "MergeSort+insert [3]");

        for (int algo = 0; algo < 5; algo++) {
            CircularSinglyLinkedList cl = new CircularSinglyLinkedList();
            cl.insert(3);
            cl.insert(1);
            cl.insert(2);
            if (algo == 0) BubbleSort.sort(cl);
            else if (algo == 1) SelectionSort.sort(cl);
            else if (algo == 2) InsertionSort.sort(cl);
            else if (algo == 3) MergeSort.sort(cl);
            else QuickSort.sort(cl);
            assertEqual(true, cl.getTail().next == cl.getHead(), "Circular sort invariant " + algo);
            assertEqual(1, cl.get(0), "Circular sort [0] " + algo);
            assertEqual(2, cl.get(1), "Circular sort [1] " + algo);
            assertEqual(3, cl.get(2), "Circular sort [2] " + algo);
        }
        System.out.println("PASS: EdgeCases (Stack dups, Infix spaces, BinaryTree, Circular sorts)");
    }

    public static void main(String[] args) {
        testLinkedList();
        testStackAndQueue();
        testTrees();
        testGraph();
        testSorting();
        testEdgeCases();
        runBenchmark();
        System.out.println("ALL TESTS PASSED.");
    }
}
