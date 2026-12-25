[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | **[ Graph ]** | [Testing & Evaluation](../TESTING_AND_EVALUATION.md)

---

# Graph (`algodat.graph`)

## Overview

| Item | Details |
| :--- | :--- |
| **Package** | `algodat.graph` |
| **Classes** | `Edge`, `Graph`, `CycleDetection`, `MST`, `Dijkstra` |
| **Design** | Supports directed/undirected × weighted/unweighted graphs, cycle detection, Kruskal & Prim MST, and Dijkstra shortest paths. |

## API Reference

| Class | Method | Description |
| :--- | :--- | :--- |
| `Graph` | `Graph(int V, boolean directed, boolean weighted)`, `addEdge(int u, int v)`, `addEdge(int u, int v, int w)` | Adjacency list + unique edge list with strict overload validation |
| `CycleDetection` | `hasCycle(Graph g)` | 3-state DFS (directed) or parent-tracking DFS (undirected) |
| `MST` | `kruskal(Graph g)`, `prim(Graph g)`, `printMST(List<Edge> mst)` | Minimum Spanning Tree via Union-Find or Min-Heap PQ |
| `Dijkstra` | `shortestPath(Graph g, int src)` | Single-source shortest paths with negative-weight guard & path reconstruction |

## Time & Space Complexity

| Algorithm | Time | Space |
| :--- | :--- | :--- |
| `CycleDetection.hasCycle` | `O(V + E)` | `O(V)` |
| `MST.kruskal` | `O(E log E)` | `O(V + E)` |
| `MST.prim` | `O((V + E) log V)` | `O(V + E)` |
| `Dijkstra.shortestPath` | `O((V + E) log V)` | `O(V + E)` |

## Usage Example

```java
Graph g = new Graph(4, false, true);
g.addEdge(0, 1, 2);
g.addEdge(1, 2, 3);
g.addEdge(0, 3, 6);
MST.printMST(MST.kruskal(g));
```

## Run Demo

```powershell
java -cp out algodat.demo.GraphDemo
```

---

[← Prev: Tree](TREE.md) | [Home](../README.md) | [Next: Technical Report →](TECHNICAL_REPORT.md)
