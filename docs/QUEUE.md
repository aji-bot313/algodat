[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | **[ Queue ]** | [Tree](TREE.md) | [Graph](GRAPH.md) | [Testing & Evaluation](../TESTING_AND_EVALUATION.md)

---

# Queue (`algodat.queue`)

## Overview

| Item | Details |
| :--- | :--- |
| **Package** | `algodat.queue` |
| **Classes** | `Queue` (interface), `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` |
| **Design** | Provides FIFO queues (linked, doubly-linked, circular array) and a priority-ordered queue. |

## API Reference

| Class | Method | Description |
| :--- | :--- | :--- |
| `Queue` | `enqueue(int v)`, `dequeue()`, `peek()`, `isEmpty()`, `size()` | Core FIFO queue ADT |
| `LinkedQueue` | Implements `Queue` | Backed by `SinglyLinkedList` |
| `DoublyLinkedQueue` | Implements `Queue` | Backed by `DoublyLinkedList` |
| `CircularArrayQueue` | `CircularArrayQueue()`, `CircularArrayQueue(int capacity)`, implements `Queue` | Dynamically resizing circular array queue |
| `PriorityQueue` | `enqueue(int data, int priority)`, `dequeue()`, `peek()`, `isEmpty()`, `size()` | Priority-ordered queue using `PriorityNode` |

## Time & Space Complexity

| Implementation | `enqueue` | `dequeue` | `peek` | Space |
| :--- | :--- | :--- | :--- | :--- |
| `LinkedQueue` | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| `DoublyLinkedQueue` | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| `CircularArrayQueue` | `O(1)` amortized | `O(1)` | `O(1)` | `O(n)` |
| `PriorityQueue` | `O(n)` | `O(1)` | `O(1)` | `O(n)` |

## Usage Example

```java
Queue q = new CircularArrayQueue(3);
q.enqueue(100);
q.enqueue(200);
System.out.println(q.dequeue()); // 100
```

## Run Demo

```powershell
java -cp out algodat.demo.QueueDemo
```

---

[← Prev: Stack](STACK.md) | [Home](../README.md) | [Next: Tree →](TREE.md)
