[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | **[ Tree ]** | [Graph](GRAPH.md) | [Testing & Evaluation](../TESTING_AND_EVALUATION.md)

---

# Tree (`algodat.tree`)

## Overview

| Item | Details |
| :--- | :--- |
| **Package** | `algodat.tree` |
| **Classes** | `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree` |
| **Design** | Covers level-order binary trees, BSTs with full 3-case deletion, and configurable Min/Max binary heaps. |

## API Reference

| Class | Method | Description |
| :--- | :--- | :--- |
| `BinaryTree` | `insert(int v)`, `inorder()`, `preorder()`, `postorder()`, `levelOrder()` | Level-order insertion and 4 traversals |
| `BinarySearchTree` | `insert(int v)`, `search(int v)`, `findMin()`, `findMax()`, `delete(int v)`, 4 traversals | BST operations including leaf, 1-child, and 2-children delete |
| `HeapTree` | `HeapTree(boolean min)`, `insert(int v)`, `peek()`, `extractRoot()`, `buildHeap(int[] arr)`, 4 traversals | Dynamic array-backed Min/Max-Heap |

## Time & Space Complexity

| Structure | `insert` | `search` / `peek` | `delete` / `extractRoot` | `buildHeap` |
| :--- | :--- | :--- | :--- | :--- |
| `BinaryTree` | `O(n)` | `O(n)` | — | — |
| `BinarySearchTree` | `O(h)` | `O(h)` | `O(h)` | — |
| `HeapTree` | `O(log n)` | `O(1)` | `O(log n)` | `O(n)` |

## Usage Example

```java
BinarySearchTree bst = new BinarySearchTree();
bst.insert(50);
bst.insert(30);
bst.insert(70);
bst.inorder(); // 30 50 70
```

## Run Demo

```powershell
java -cp out algodat.demo.TreeDemo
```

---

[← Prev: Queue](QUEUE.md) | [Home](../README.md) | [Next: Graph →](GRAPH.md)
