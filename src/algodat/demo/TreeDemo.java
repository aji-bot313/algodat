package algodat.demo;

import algodat.tree.*;

public class TreeDemo {
    public static void main(String[] a) {
        run();
    }

    public static void run() {
        System.out.println("\n===== TREE DEMO (by Aijiazi) =====");
        BinarySearchTree b = new BinarySearchTree();
        b.insert(50);
        b.insert(30);
        b.insert(70);
        b.inorder(b.root);
        System.out.println();

        HeapTree h = new HeapTree(true);
        h.buildHeap(new int[] { 9, 4, 7, 1 });
        h.printHeap();
    }
}
