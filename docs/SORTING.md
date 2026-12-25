[Home](../README.md) | [Linked List](LINKED_LIST.md) | **[ Sorting ]** | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Testing & Evaluation](../TESTING_AND_EVALUATION.md)

---

# Sorting (`algodat.sorting`)

## Overview

| Item | Details |
| :--- | :--- |
| **Package** | `algodat.sorting` |
| **Classes** | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` |
| **Design** | Each class exposes `public static void sort(LinkedList list)` operating directly on `algodat.linkedlist.LinkedList` via `getHead`/`setHead`/`setTail`. |

## API Reference

| Class | Method | Description |
| :--- | :--- | :--- |
| `BubbleSort` | `public static void sort(LinkedList list)` | Repeatedly swaps adjacent out-of-order nodes |
| `SelectionSort` | `public static void sort(LinkedList list)` | Selects minimum node per pass |
| `InsertionSort` | `public static void sort(LinkedList list)` | Inserts each node into sorted prefix |
| `MergeSort` | `public static void sort(LinkedList list)` | Divide-and-conquer merge sort on linked nodes |
| `QuickSort` | `public static void sort(LinkedList list)` | Partition-based quicksort on linked nodes |

## Time & Space Complexity

| Algorithm | Best | Average | Worst | Space |
| :--- | :--- | :--- | :--- | :--- |
| `BubbleSort` | `O(n)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `SelectionSort` | `O(n^2)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `InsertionSort` | `O(n)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `MergeSort` | `O(n log n)` | `O(n log n)` | `O(n log n)` | `O(log n)` stack |
| `QuickSort` | `O(n log n)` | `O(n log n)` | `O(n^2)` | `O(log n)` stack |

## Usage Example

```java
SinglyLinkedList list = new SinglyLinkedList();
list.insert(42);
list.insert(8);
list.insert(17);
MergeSort.sort(list);
list.printList(); // 8 17 42
```

## Run Demo

```powershell
java -cp out algodat.demo.SortingDemo
```

---

[← Prev: Linked List](LINKED_LIST.md) | [Home](../README.md) | [Next: Stack →](STACK.md)
