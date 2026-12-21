[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | **[ Technical Report ]**

---

# Algodat Technical Report

## 1. Architecture & Package Dependencies

The `algodat` library is organized into cohesive, zero-dependency Java 17+ packages. `algodat.demo` exercises all modules, while `algodat.sorting`, `algodat.stack`, and `algodat.queue` compose `algodat.linkedlist` structures.

```mermaid
flowchart TD
    demo["algodat.demo"] --> linkedlist["algodat.linkedlist"]
    demo --> sorting["algodat.sorting"]
    demo --> stack["algodat.stack"]
    demo --> queue["algodat.queue"]
    demo --> tree["algodat.tree"]
    demo --> graph["algodat.graph"]
    sorting --> linkedlist
    stack --> linkedlist
    queue --> linkedlist
```

## 2. Big-O Complexity Summary Matrix

| Module | Data Structure / Algorithm | Best | Average | Worst | Space |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `linkedlist` | `SinglyLinkedList` / `CircularSinglyLinkedList` (`insert`) | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| `linkedlist` | `DoublyLinkedList` / `CircularDoublyLinkedList` (`get`/`set`) | `O(1)` | `O(n/2)` | `O(n/2)` | `O(n)` |
| `sorting` | `BubbleSort` / `InsertionSort` | `O(n)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `sorting` | `SelectionSort` | `O(n^2)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `sorting` | `MergeSort` | `O(n log n)` | `O(n log n)` | `O(n log n)` | `O(log n)` |
| `sorting` | `QuickSort` | `O(n log n)` | `O(n log n)` | `O(n^2)` | `O(log n)` |
| `stack` | `LinkedStack` (`push`/`pop`/`peek`) | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| `queue` | `LinkedQueue` / `DoublyLinkedQueue` / `CircularArrayQueue` | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| `queue` | `PriorityQueue` (`enqueue` / `dequeue`) | `O(1)` / `O(1)` | `O(n)` / `O(1)` | `O(n)` / `O(1)` | `O(n)` |
| `tree` | `BinarySearchTree` (`insert`/`search`/`delete`) | `O(log n)` | `O(log n)` | `O(n)` | `O(n)` |
| `tree` | `HeapTree` (`insert`/`extractRoot` / `buildHeap`) | `O(1)` / `O(n)` | `O(log n)` / `O(n)` | `O(log n)` / `O(n)` | `O(n)` |
| `graph` | `CycleDetection` (`hasCycle`) | `O(V + E)` | `O(V + E)` | `O(V + E)` | `O(V)` |
| `graph` | `MST.kruskal` | `O(E log E)` | `O(E log E)` | `O(E log E)` | `O(V + E)` |
| `graph` | `MST.prim` / `Dijkstra.shortestPath` | `O((V + E) log V)` | `O((V + E) log V)` | `O((V + E) log V)` | `O(V + E)` |

## 3. Testing & Evaluation Results

| Demo Runner | Verified Behaviors | Status |
| :--- | :--- | :--- |
| `LinkedListDemo` | `SinglyLinkedList` insert/print, `CircularDoublyLinkedList` circular traversal, `Student` model | Passed |
| `SortingDemo` | `LinkedList` sorting (`8 17 42 93`) | Passed |
| `StackDemo` | `LinkedStack` LIFO pop (`20`), `InfixToPostfix` (`A+B*(C-D)` -> `ABCD-*+`) | Passed |
| `QueueDemo` | `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue(3)` resize, `PriorityQueue`, Palindrome check | Passed |
| `TreeDemo` | `BinarySearchTree` inorder (`30 50 70`), `HeapTree` extraction (`1 4 7 9`) | Passed |
| `GraphDemo` | `MST.kruskal` (total weight `11`), `Dijkstra` shortest paths & unreachable vertex `V4` | Passed |

## 4. Packaging Instructions

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

---

[← Prev: Graph](GRAPH.md) | [Home](../README.md) | Next: —
