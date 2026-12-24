# Testing and Evaluation — `algodat`

## 1. Test Suite Overview (`algodat.test.AlgodatTest`)

`algodat.test.AlgodatTest` is a self-contained, zero-dependency assertion and benchmark runner. It uses a custom `assertEqual(Object expected, Object actual, String label)` helper and `verifySorted(SinglyLinkedList list, String name)` check, throwing `RuntimeException` on any mismatch.

### Execution Command
```powershell
java -cp out algodat.test.AlgodatTest
```

---

## 2. Unit Test Results

All **65 assertions** and **5 sorting verification checks** passed with **0 failures**:

| Test Group | Modules Covered | Checks | Status |
| :--- | :--- | :--- | :--- |
| `testLinkedList()` | `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList` | 26 `assertEqual` | PASS |
| `testStackAndQueue()` | `LinkedStack`, `InfixToPostfix`, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityQueue` | 17 `assertEqual` | PASS |
| `testTrees()` | `BinarySearchTree`, `HeapTree` (Min & Max) | 13 `assertEqual` | PASS |
| `testGraph()` | `MST` (`kruskal`, `prim`), `Dijkstra.shortestPaths`, `CycleDetection.hasCycleDirected` | 9 `assertEqual` | PASS |
| `testSorting()` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` | 5 `verifySorted` | PASS |
| **Total** | **All Core Packages** | **70 checks** | **ALL PASSED** |

---

## 3. Sorting Benchmark (`N = 1000`, Worst-Case Reversed `SinglyLinkedList`)

Measured with `System.nanoTime()` in microseconds (`us`) on a reversed `SinglyLinkedList` of `1000` elements (`1000` down to `1`):

| Algorithm | Measured Time (`us`) | Observed Behavior |
| :--- | :--- | :--- |
| `InsertionSort` | `32 us` | Inserts each element at the head of the sorted list in O(1) on reversed input |
| `MergeSort` | `482 us` | Consistent O(n log n) split-and-merge |
| `SelectionSort` | `3190 us` | O(n²) comparisons with O(n) data swaps |
| `BubbleSort` | `5701 us` | O(n²) comparisons and adjacent data swaps |
| `QuickSort` | `8428 us` | First-element pivot degrades to O(n²) on reversed input |

---

## 4. Evaluation & Trade-Offs

1. **Zero-Dependency Portability**: Compiles and runs with standard JDK 17+ (`javac`, `java`, `jar`) without external libraries.
2. **`LinkedStack` Top-at-Tail**: `pop()` and `peek()` run in O(n) because they access the tail of `SinglyLinkedList`; switching the top to `head` would make them O(1).
3. **`HeapTree.insert(v)`**: Currently runs an O(n) bottom-up `sift` loop; using O(log n) sift-up would match standard heap insertion complexity.
4. **Sorting `tail` Pointer**: `InsertionSort`, `MergeSort`, and `QuickSort` relink nodes and call `setHead(...)` without updating `tail`.
5. **QuickSort Pivot**: First-element pivot selection degrades to O(n²) on sorted/reversed inputs; median-of-three or random pivot selection would prevent this.
