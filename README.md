**[ Home ]** | [Linked List](docs/LINKED_LIST.md) | [Sorting](docs/SORTING.md) | [Stack](docs/STACK.md) | [Queue](docs/QUEUE.md) | [Tree](docs/TREE.md) | [Graph](docs/GRAPH.md) | [Testing & Evaluation](TESTING_AND_EVALUATION.md)

---

# Algodat — Java 17+ Algorithms & Data Structures Library

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Dependencies](https://img.shields.io/badge/Dependencies-Zero-brightgreen)
![Build](https://img.shields.io/badge/Build-javac%20%2F%20jar-blue)

A clean, zero-dependency, packaged Java 17+ library implementing core data structures and algorithms with full API documentation, interactive demos, and a technical complexity report.

## Module Index

| Package | Key Classes | Documentation | Demo Runner |
| :--- | :--- | :--- | :--- |
| `algodat.linkedlist` | `Node`, `DoubleNode`, `LinkedList`, `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList`, `Student` | [LINKED_LIST.md](docs/LINKED_LIST.md) | `algodat.demo.LinkedListDemo` |
| `algodat.sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` | [SORTING.md](docs/SORTING.md) | `algodat.demo.SortingDemo` |
| `algodat.stack` | `Stack`, `LinkedStack`, `InfixToPostfix` | [STACK.md](docs/STACK.md) | `algodat.demo.StackDemo` |
| `algodat.queue` | `Queue`, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` | [QUEUE.md](docs/QUEUE.md) | `algodat.demo.QueueDemo` |
| `algodat.tree` | `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree` | [TREE.md](docs/TREE.md) | `algodat.demo.TreeDemo` |
| `algodat.graph` | `Edge`, `Graph`, `CycleDetection`, `MST`, `Dijkstra` | [GRAPH.md](docs/GRAPH.md) | `algodat.demo.GraphDemo` |
| `algodat.demo` | `LinkedListDemo`, `SortingDemo`, `StackDemo`, `QueueDemo`, `TreeDemo`, `GraphDemo`, `AllDemos` | [TESTING_AND_EVALUATION.md](TESTING_AND_EVALUATION.md) | `algodat.demo.AllDemos` |
| `algodat.test` | `AlgodatTest` | [TESTING_AND_EVALUATION.md](TESTING_AND_EVALUATION.md) | `algodat.test.AlgodatTest` |

## Directory Structure

```text
.
├── .gitignore
├── README.md
├── docs/
│   ├── LINKED_LIST.md
│   ├── SORTING.md
│   ├── STACK.md
│   ├── QUEUE.md
│   ├── TREE.md
│   └── GRAPH.md
│
└── src/
    └── algodat/
        ├── demo/
        ├── graph/
        ├── linkedlist/
        ├── queue/
        ├── sorting/
        ├── stack/
        └── tree/
```

## Quick Start

### PowerShell (Windows)

```powershell
# Compile all sources to out/
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })

# Run all tests & benchmark
java -cp out algodat.test.AlgodatTest

# Run all demos sequentially
java -cp out algodat.demo.AllDemos

# Run a single demo
java -cp out algodat.demo.GraphDemo

# Package into a JAR and run from it
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

### Bash (Linux / macOS)

```bash
# Compile all sources to out/
javac -d out $(find src -name "*.java")

# Run all tests & benchmark
java -cp out algodat.test.AlgodatTest

# Run all demos sequentially
java -cp out algodat.demo.AllDemos

# Run a single demo
java -cp out algodat.demo.GraphDemo

# Package into a JAR and run from it
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

---

Prev: — | **[ Home ]** | [Next: Linked List →](docs/LINKED_LIST.md)
