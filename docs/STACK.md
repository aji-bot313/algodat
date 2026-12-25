[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | **[ Stack ]** | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Testing & Evaluation](../TESTING_AND_EVALUATION.md)

---

# Stack (`algodat.stack`)

## Overview

| Item | Details |
| :--- | :--- |
| **Package** | `algodat.stack` |
| **Classes** | `Stack` (interface), `LinkedStack`, `InfixToPostfix` |
| **Design** | `LinkedStack` composes `SinglyLinkedList` for `O(1)` LIFO operations. |

## API Reference

| Class | Method | Description |
| :--- | :--- | :--- |
| `Stack` | `push(int v)`, `pop()`, `peek()`, `isEmpty()`, `size()` | Core LIFO stack ADT |
| `LinkedStack` | Implements `Stack` | Linked-list-backed stack |
| `InfixToPostfix` | `convert(String expr)` | Converts infix expression to postfix using operator precedence |

## Time & Space Complexity

| Operation | Time | Space |
| :--- | :--- | :--- |
| `push(v)` | `O(1)` | `O(1)` |
| `pop()` / `peek()` | `O(1)` | `O(1)` |
| `InfixToPostfix.convert(expr)` | `O(n)` | `O(n)` |

## Usage Example

```java
Stack st = new LinkedStack();
st.push(10);
st.push(20);
System.out.println(st.pop()); // 20
System.out.println(InfixToPostfix.convert("A+B*(C-D)")); // ABCD-*+
```

## Run Demo

```powershell
java -cp out algodat.demo.StackDemo
```

---

[← Prev: Sorting](SORTING.md) | [Home](../README.md) | [Next: Queue →](QUEUE.md)
