[Home](../README.md) | **[ Linked List ]** | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Testing & Evaluation](../TESTING_AND_EVALUATION.md)

---

# Linked List (`algodat.linkedlist`)

## Overview

| Item | Details |
| :--- | :--- |
| **Package** | `algodat.linkedlist` |
| **Classes** | `Node`, `DoubleNode`, `LinkedList` (abstract), `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList`, `Student` |
| **Key Invariants** | `CircularSinglyLinkedList` maintains `tail.next == head`; `CircularDoublyLinkedList` maintains `tail.next == head` and `head.prev == tail`. |

## API Reference

| Class | Method | Description |
| :--- | :--- | :--- |
| `LinkedList` | `getHead()`, `setHead(Node)`, `getTail()`, `setTail(Node)`, `getLength()`, `isEmpty()` | Accessors and mutators for list metadata |
| `SinglyLinkedList` | `insert(int v)`, `remove(int v)`, `get(int i)`, `set(int i, int v)`, `printList()` | Standard singly linked list operations |
| `CircularSinglyLinkedList` | `insert(int v)`, `remove(int v)`, `printList()` | Circular singly linked list with `do-while` traversal |
| `DoublyLinkedList` | `insert(int v)`, `remove(int v)`, `get(int i)`, `set(int i, int v)`, `printList()`, `printReverse()` | Bidirectional `O(n/2)` indexed doubly linked list |
| `CircularDoublyLinkedList` | `insert(int v)`, `remove(int v)`, `printList()`, `printReverse()` | Circular doubly linked list with `do-while` traversal |

## Time & Space Complexity

| Operation | Singly / Circular Singly | Doubly / Circular Doubly |
| :--- | :--- | :--- |
| `insert(v)` (tail) | `O(1)` | `O(1)` |
| `remove(v)` | `O(n)` | `O(n)` |
| `get(i)` / `set(i, v)` | `O(n)` | `O(n/2)` |
| `printList()` | `O(n)` | `O(n)` |
| Space | `O(n)` | `O(n)` |

## Usage Example

```java
SinglyLinkedList s = new SinglyLinkedList();
s.insert(10);
s.insert(20);
s.printList(); // 10 20

CircularDoublyLinkedList cd = new CircularDoublyLinkedList();
cd.insert(1);
cd.insert(2);
cd.printReverse(); // 2 1
```

## Run Demo

```powershell
java -cp out algodat.demo.LinkedListDemo
```

---

[← Prev: Home](../README.md) | [Home](../README.md) | [Next: Sorting →](SORTING.md)
