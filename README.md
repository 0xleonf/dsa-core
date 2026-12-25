# dsa-core

[![Java](https://img.shields.io/badge/Java-17%2B-orange)](#requirements)
[![Tests](https://img.shields.io/badge/Tests-JUnit%205%20(53%20passing)-brightgreen)](#testing)
[![Dependencies](https://img.shields.io/badge/Runtime%20Dependencies-None-blue)](#design-constraints)

Standalone Java data structures and algorithms library built from scratch with **zero runtime dependencies** and **no built-in `java.util` collection types**.

---

## Table of Contents

- [Design Constraints](#design-constraints)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Using the `.jar` Library](#using-the-jar-library)
- [Building the `.jar` from Source](#building-the-jar-from-source)
- [API Documentation](#api-documentation)
  - [linkedlist](#linkedlist)
  - [stack](#stack)
  - [queue](#queue)
  - [tree](#tree)
  - [graph](#graph)
  - [sorting](#sorting)
  - [searching](#searching)
- [Error & Null-Safety Contracts](#error--null-safety-contracts)
- [Testing](#testing)

---

## Design Constraints

- **No `java.util` data structures**: none of `List`, `ArrayList`, `LinkedList`, `Map`, `HashMap`, `Set`, `HashSet`, `Queue`, `Deque`, `ArrayDeque`, `PriorityQueue`, `Arrays`, or `Collections` are used anywhere in the library or tests.
- Allowed standard JDK utilities only: `java.util.Iterator`, `java.util.NoSuchElementException`, `java.util.Objects`, `java.util.function.Consumer`.
- Collection/traversal return values use plain arrays (`Object[]` or typed inner-class arrays such as `Edge<T>[]`, `Distance<T>[]`, `MstEdge<T>[]`).
- Each package directory is **self-contained**, except `stack` and `queue` which depend on `linkedlist.LinkedList<T>` (and `linkedlist.SinglyLinkedList<T>` as default backing list).

---

## Project Structure

```text
dsa-core/
├── .github/workflows/
│   └── release.yml
├── linkedlist/
│   ├── LinkedList.java
│   ├── SinglyLinkedList.java
│   ├── DoublyLinkedList.java
│   ├── CircularSinglyLinkedList.java
│   ├── CircularDoublyLinkedList.java
│   ├── LinkedListTest.java
│   └── README.md
├── stack/
│   ├── Stack.java
│   ├── StackTest.java
│   └── README.md
├── queue/
│   ├── Queue.java
│   ├── QueueTest.java
│   └── README.md
├── tree/
│   ├── BinaryTree.java
│   ├── BinaryTreeTest.java
│   └── README.md
├── graph/
│   ├── Graph.java
│   ├── GraphTest.java
│   └── README.md
├── sorting/
│   ├── Sorting.java
│   ├── SortingTest.java
│   └── README.md
├── searching/
│   ├── Searching.java
│   ├── SearchingTest.java
│   └── README.md
├── lib/        # (gitignored) junit-platform-console-standalone jar
├── out/        # (gitignored) compiled bytecode
└── README.md
```

---

## Requirements

| Tool | Version | Purpose |
|---|---|---|
| JDK (`javac`, `java`) | 17+ | Required to use the `.jar` or build from source (verified on JDK 25) |
| `dsa-core-<version>.jar` | Latest release | Prebuilt library from [GitHub Releases](https://github.com/0xleonf/dsa-core/releases) |
| JUnit Platform Console Standalone | 1.10.2 | Optional — running unit tests only (`lib/`) |

Verify Java is installed:

```powershell
java -version
javac -version
```

---

## Using the `.jar` Library

### 1. Prepare Your Project

1. Download `dsa-core-1.1.0.jar` (or latest version) from [GitHub Releases](https://github.com/0xleonf/dsa-core/releases).
2. Create a project folder and place the `.jar` inside a `lib/` subfolder:

```text
my-project/
├── lib/
│   └── dsa-core-1.1.0.jar
└── Main.java
```

### 2. Write Your Code (`Main.java`)

```java
import linkedlist.DoublyLinkedList;
import linkedlist.LinkedList;
import tree.BinaryTree;
import graph.Graph;
import sorting.Sorting;
import searching.Searching;

public class Main {
    public static void main(String[] args) {
        // Linked List
        LinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addFirst(0);
        System.out.println("List: " + list);

        // Binary Tree
        BinaryTree<Integer> tree = new BinaryTree<>(1);
        tree.insertLeft(tree.getRoot(), 2);
        tree.insertRight(tree.getRoot(), 3);
        System.out.println("In-order: " + java.util.Arrays.toString(tree.dfsInOrder()));

        // Graph + MST
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 2);
        g.addEdge("B", "C", 1);
        System.out.println("Kruskal edges: " + g.kruskal().length);

        // Sorting & Searching
        Integer[] arr = {64, 25, 12, 22, 11};
        Sorting.mergeSort(arr);
        System.out.println("Index of 22: " + Searching.binarySearch(arr, 22));
    }
}
```

### 3. Compile & Run

**Windows (PowerShell / CMD):**

```powershell
javac -cp lib\dsa-core-1.1.0.jar Main.java
java -cp ".;lib\dsa-core-1.1.0.jar" Main
```

**Linux / macOS:**

```bash
javac -cp lib/dsa-core-1.1.0.jar Main.java
java -cp ".:lib/dsa-core-1.1.0.jar" Main
```

### 4. Using in an IDE (Optional)

- **VS Code / VSCodium**: Install *Extension Pack for Java* → open `my-project/` → in **JAVA PROJECTS → Referenced Libraries**, click `+` and select `lib/dsa-core-1.1.0.jar`.
- **IntelliJ IDEA**: **File → Project Structure → Libraries → `+` → Java** → select `lib/dsa-core-1.1.0.jar`.
- **Eclipse**: Right-click project → **Build Path → Configure Build Path → Libraries → Add External JARs...** → select `lib/dsa-core-1.1.0.jar`.

---

## Building the `.jar` from Source

If you prefer building locally instead of downloading from Releases:

```powershell
$sources = Get-ChildItem linkedlist,stack,queue,tree,graph,sorting,searching -Filter *.java |
           Where-Object { $_.Name -notlike '*Test.java' } |
           ForEach-Object { $_.FullName }
javac -d out $sources
jar cf dsa-core-1.1.0.jar -C out .
```

### Automated Releases

Every tag matching `v*` triggers [.github/workflows/release.yml](.github/workflows/release.yml), which compiles the library on JDK 17, runs all JUnit 5 tests, packages `dsa-core-<version>.jar`, and publishes it to [GitHub Releases](https://github.com/0xleonf/dsa-core/releases).

```powershell
git tag -a v1.2.0 -m "Release v1.2.0"
git push origin v1.2.0
```

---

## API Documentation

### `linkedlist`

See full package docs in [linkedlist/README.md](linkedlist/README.md).

**Implementations** (all implement `linkedlist.LinkedList<T> extends Iterable<T>` and expose a no-argument constructor):

| Class | Internal Pointers | Extra Methods | `toString()` Example |
|---|---|---|---|
| `SinglyLinkedList<T>` | `head`, `tail` | — | `[1 -> 2 -> 3]` |
| `DoublyLinkedList<T>` | `head`, `tail` | `Object[] toArrayReverse()` | `[1 <-> 2 <-> 3]` |
| `CircularSinglyLinkedList<T>` | `tail` (`tail.next` is head) | `void rotate()` | `[1 -> 2 -> 3 (cycle)]` |
| `CircularDoublyLinkedList<T>` | `head` (`head.prev` is tail) | `void rotateForward()`, `void rotateBackward()`, `Object[] toArrayReverse()` | `[1 <-> 2 <-> 3 (cycle)]` |

**Note**: `linkedlist.LinkedList` shares its simple name with `java.util.LinkedList`; import only `linkedlist.LinkedList` or use the fully qualified name if both appear in the same file.

**Method Signatures & Time Complexity (`LinkedList<T>`)**:

| Signature | Singly | Doubly | Circular Singly | Circular Doubly |
|---|---|---|---|---|
| `void addFirst(T value)` | O(1) | O(1) | O(1) | O(1) |
| `void addLast(T value)` | O(1) | O(1) | O(1) | O(1) |
| `void addAt(int index, T value)` | O(n) | O(n)* | O(n) | O(n)* |
| `T removeFirst()` | O(1) | O(1) | O(1) | O(1) |
| `T removeLast()` | O(n) | O(1) | O(n) | O(1) |
| `T removeAt(int index)` | O(n) | O(n)* | O(n) | O(n)* |
| `T get(int index)` | O(n) | O(n)* | O(n) | O(n)* |
| `T getFirst()` / `T getLast()` | O(1) | O(1) | O(1) | O(1) |
| `int indexOf(T value)` | O(n) | O(n) | O(n) | O(n) |
| `boolean contains(T value)` | O(n) | O(n) | O(n) | O(n) |
| `void reverse()` | O(n) | O(n) | O(n) | O(n) |
| `void clear()` | O(1) | O(1) | O(1) | O(1) |
| `int size()` / `boolean isEmpty()` | O(1) | O(1) | O(1) | O(1) |
| `Object[] toArray()` | O(n) | O(n) | O(n) | O(n) |
| `Iterator<T> iterator()` | O(1) step | O(1) step | O(1) step | O(1) step |

*\*`DoublyLinkedList` and `CircularDoublyLinkedList` traverse from the closer end (`index < size / 2`).*

```java
import linkedlist.CircularDoublyLinkedList;
import linkedlist.DoublyLinkedList;
import linkedlist.LinkedList;

LinkedList<Integer> list = new DoublyLinkedList<>();
list.addFirst(1);
list.addLast(3);
list.addAt(1, 2);
list.reverse();
Object[] forward = list.toArray();                                   // [3, 2, 1]
Object[] back = ((DoublyLinkedList<Integer>) list).toArrayReverse(); // [1, 2, 3]

CircularDoublyLinkedList<String> ring = new CircularDoublyLinkedList<>();
ring.addLast("A"); ring.addLast("B"); ring.addLast("C");
ring.rotateForward();                                                // ["B", "C", "A"]
ring.rotateBackward();                                               // ["A", "B", "C"]
```

---

### `stack`

See full package docs in [stack/README.md](stack/README.md).

`public class Stack<T> implements Iterable<T>` — LIFO stack backed by `linkedlist.LinkedList<T>` (defaults to `SinglyLinkedList<T>`).

**Constructors**:
- `public Stack()` — uses `SinglyLinkedList<T>`
- `public Stack(LinkedList<T> backingList)` — uses any `LinkedList<T>` implementation; throws `NullPointerException` if `backingList` is `null`

| Signature | Time | Notes |
|---|---|---|
| `void push(T value)` | O(1) | Delegates to `addFirst` |
| `T pop()` | O(1) | Delegates to `removeFirst`; throws `NoSuchElementException` when empty |
| `T peek()` | O(1) | Delegates to `getFirst`; throws `NoSuchElementException` when empty |
| `boolean contains(T value)` | O(n) | Supports `null` values |
| `int size()` / `boolean isEmpty()` / `void clear()` | O(1) | — |
| `Object[] toArray()` | O(n) | Top-to-bottom order |
| `Iterator<T> iterator()` | O(1) step | Top-to-bottom order |
| `String toString()` | O(n) | Delegates to backing list's `toString()` |

---

### `queue`

See full package docs in [queue/README.md](queue/README.md).

`public class Queue<T> implements Iterable<T>` — FIFO queue backed by `linkedlist.LinkedList<T>` (defaults to `SinglyLinkedList<T>`).

**Constructors**:
- `public Queue()` — uses `SinglyLinkedList<T>`
- `public Queue(LinkedList<T> backingList)` — uses any `LinkedList<T>` implementation; throws `NullPointerException` if `backingList` is `null`

| Signature | Time | Notes |
|---|---|---|
| `void enqueue(T value)` | O(1) | Delegates to `addLast` |
| `T dequeue()` | O(1) | Delegates to `removeFirst`; throws `NoSuchElementException` when empty |
| `T peek()` | O(1) | Delegates to `getFirst`; throws `NoSuchElementException` when empty |
| `boolean contains(T value)` | O(n) | Supports `null` values |
| `int size()` / `boolean isEmpty()` / `void clear()` | O(1) | — |
| `Object[] toArray()` | O(n) | Front-to-back order |
| `Iterator<T> iterator()` | O(1) step | Front-to-back order |
| `String toString()` | O(n) | Delegates to backing list's `toString()` |

---

### `tree`

See full package docs in [tree/README.md](tree/README.md).

**Classes**:
- `tree.BinaryTree<T>`
- `tree.BinaryTree.Node<T>`
  - Constructors: `Node(T value)`, `Node(T value, Node<T> left, Node<T> right)`
  - Methods: `getValue()`, `getLeft()`, `getRight()`, `setLeft(Node<T>)`, `setRight(Node<T>)`

**Constructors (`BinaryTree<T>`)**:
- `public BinaryTree()` — empty tree
- `public BinaryTree(T rootValue)` — single-node tree
- `public BinaryTree(Node<T> root)` — wraps existing node hierarchy

**Method Signatures & Complexity**:

| Signature | Order / Behavior | Time | Space |
|---|---|---|---|
| `Node<T> getRoot()` / `void setRoot(Node<T> root)` | Root accessor/mutator | O(1) | O(1) |
| `boolean isEmpty()` | `root == null` | O(1) | O(1) |
| `void insertLeft(Node<T> parent, T value)` | Replaces left child of `parent` | O(1) | O(1) |
| `void insertRight(Node<T> parent, T value)` | Replaces right child of `parent` | O(1) | O(1) |
| `Object[] dfsPreOrder()` | Root → Left → Right | O(n) | O(n) |
| `Object[] dfsInOrder()` | Left → Root → Right | O(n) | O(n) |
| `Object[] dfsPostOrder()` | Left → Right → Root | O(n) | O(n) |
| `Object[] bfs()` | Level-order (fixed-size array queue) | O(n) | O(n) |
| `void forEachPreOrder(Consumer<T> action)` | Callback, Root → Left → Right | O(n) | O(h) |
| `void forEachInOrder(Consumer<T> action)` | Callback, Left → Root → Right | O(n) | O(h) |
| `void forEachPostOrder(Consumer<T> action)` | Callback, Left → Right → Root | O(n) | O(h) |
| `int height()` | `-1` if empty, `0` for single node | O(n) | O(h) |
| `int size()` | Node count | O(n) | O(h) |
| `String toString()` | Unicode box-drawing representation (`"Empty"` if empty) | O(n) | O(n) |

```java
import tree.BinaryTree;

BinaryTree<Integer> tree = new BinaryTree<>(1);
tree.insertLeft(tree.getRoot(), 2);
tree.insertRight(tree.getRoot(), 3);

Object[] pre  = tree.dfsPreOrder();  // [1, 2, 3]
Object[] in   = tree.dfsInOrder();   // [2, 1, 3]
Object[] post = tree.dfsPostOrder(); // [2, 3, 1]
Object[] bfs  = tree.bfs();          // [1, 2, 3]
```

---

### `graph`

See full package docs in [graph/README.md](graph/README.md).

Implemented using manual singly linked vertex lists and per-vertex singly linked adjacency edge lists.

**Constructors**:
- `public Graph()` — undirected weighted graph
- `public Graph(boolean directed)` — directed or undirected weighted graph

**Public Inner Types**:
- `Graph.Edge<T>` — `new Edge<>(T target, double weight)`, `T getTarget()`, `double getWeight()`, `equals`, `hashCode`
- `Graph.Distance<T>` — `new Distance<>(T vertex, double distance)`, `T getVertex()`, `double getDistance()`
- `Graph.MstEdge<T>` — `new MstEdge<>(T from, T to, double weight)`, `T getFrom()`, `T getTo()`, `double getWeight()`, `toString()`

**Method Signatures & Complexity**:

| Signature | Time | Notes |
|---|---|---|
| `void addVertex(T vertex)` | O(V) | No-op if vertex already exists |
| `void addEdge(T from, T to)` | O(V + deg) | Default weight `1.0`; auto-creates vertices |
| `void addEdge(T from, T to, double weight)` | O(V + deg) | Deduplicates identical `(target, weight)` edges |
| `void removeEdge(T from, T to)` | O(V + deg) | Removes both directions when undirected |
| `void removeVertex(T vertex)` | O(V + E) | Removes vertex and all incident edges |
| `Object[] getVertices()` | O(V) | Snapshot array of vertices |
| `Edge<T>[] getEdges(T vertex)` | O(V + deg) | Empty array if vertex absent |
| `boolean hasVertex(T vertex)` | O(V) | — |
| `boolean hasEdge(T from, T to)` | O(V + deg) | — |
| `int vertexCount()` | O(1) | — |
| `int edgeCount()` | O(V) | Undirected edges counted once |
| `boolean isDirected()` | O(1) | — |
| `Object[] dfs(T start)` | O(V² + E) | Recursive DFS; empty array if `start` absent |
| `Object[] dfsIterative(T start)` | O(V² + E) | Iterative DFS with array stack |
| `Object[] bfs(T start)` | O(V² + E) | BFS with array queue |
| `void forEachDfs(T start, Consumer<T> action)` | O(V² + E) | — |
| `void forEachBfs(T start, Consumer<T> action)` | O(V² + E) | — |
| `Object[] shortestPath(T from, T to)` | O(V² + E) | Unweighted shortest path via BFS; empty if unreachable |
| `Distance<T>[] dijkstra(T start)` | O(V² + E) | Non-negative edge weights; unreachable = `Double.POSITIVE_INFINITY` |
| `MstEdge<T>[] prim(T start)` | O(V² + E) | Undirected only; covers reachable component from `start` |
| `MstEdge<T>[] kruskal()` | O(E²) | Undirected only; insertion sort + DSU (path halving & union by rank) |
| `String toString()` | O(V + E) | Adjacency list string (shows weights when `!= 1.0`) |

*Note: Complexity reflects linear vertex-index lookups (`indexOf`) used in place of `HashMap`.*

```java
import graph.Graph;

Graph<String> g = new Graph<>(false);
g.addEdge("A", "B", 4);
g.addEdge("A", "C", 2);
g.addEdge("B", "C", 1);
g.addEdge("C", "D", 3);

Object[] path = g.shortestPath("A", "D");
Graph.Distance<String>[] distances = g.dijkstra("A");
Graph.MstEdge<String>[] primMst = g.prim("A");
Graph.MstEdge<String>[] kruskalMst = g.kruskal();
```

---

### `sorting`

See full package docs in [sorting/README.md](sorting/README.md).

Non-instantiable utility class `sorting.Sorting`. All methods sort **in place** on `<T extends Comparable<T>> T[]`.

| Signature | Best | Average | Worst | Extra Space | Stable | Implementation Detail |
|---|---|---|---|---|---|---|
| `static <T extends Comparable<T>> void bubbleSort(T[] arr)` | O(n) | O(n²) | O(n²) | O(1) | Yes | Early-exit `swapped` flag |
| `static <T extends Comparable<T>> void insertionSort(T[] arr)` | O(n) | O(n²) | O(n²) | O(1) | Yes | Shift-based insertion |
| `static <T extends Comparable<T>> void selectionSort(T[] arr)` | O(n²) | O(n²) | O(n²) | O(1) | No | At most `n - 1` swaps |
| `static <T extends Comparable<T>> void shellSort(T[] arr)` | O(n log n) | O(n^1.5) | O(n²) | O(1) | No | Halving gap sequence (`n / 2`) |
| `static <T extends Comparable<T>> void mergeSort(T[] arr)` | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes | Single auxiliary array allocated once |
| `static <T extends Comparable<T>> void quickSort(T[] arr)` | O(n log n) | O(n log n) | O(n²) | O(log n) | No | Hoare-style partition, middle pivot |

```java
import sorting.Sorting;

Integer[] nums = {64, 25, 12, 22, 11};
Sorting.mergeSort(nums); // [11, 12, 22, 25, 64]

String[] words = {"pear", "apple", "orange", "banana"};
Sorting.quickSort(words); // ["apple", "banana", "orange", "pear"]
```

---

### `searching`

See full package docs in [searching/README.md](searching/README.md).

Non-instantiable utility class `searching.Searching`. Returns zero-based index or `-1` if not found.

| Signature | Time | Space | Precondition |
|---|---|---|---|
| `static <T> int linearSearch(T[] arr, T target)` | O(n) | O(1) | Any array (supports `null` elements and target) |
| `static <T extends Comparable<T>> int binarySearch(T[] arr, T target)` | O(log n) | O(1) | Array must be sorted in ascending order |

```java
import searching.Searching;

Integer[] unsorted = {7, 2, null, 9};
int a = Searching.linearSearch(unsorted, null); // 2

Integer[] sorted = {1, 3, 5, 7, 9, 11};
int b = Searching.binarySearch(sorted, 7);      // 3
```

---

## Error & Null-Safety Contracts

| Component | Condition | Behavior |
|---|---|---|
| `LinkedList` | `removeFirst` / `removeLast` / `getFirst` / `getLast` on empty list | Throws `NoSuchElementException` |
| `LinkedList` | `get` / `removeAt` with `index < 0` or `index >= size` | Throws `IndexOutOfBoundsException` |
| `LinkedList` | `addAt` with `index < 0` or `index > size` | Throws `IndexOutOfBoundsException` |
| `LinkedList` | `next()` when iterator exhausted | Throws `NoSuchElementException` |
| `LinkedList` | `null` elements stored and searched | Supported via `Objects.equals` |
| `Stack` / `Queue` | `new Stack<>(null)` / `new Queue<>(null)` | Throws `NullPointerException("Backing list cannot be null")` |
| `BinaryTree` | `insertLeft(null, v)` / `insertRight(null, v)` | Throws `IllegalArgumentException` |
| `BinaryTree` | `forEach*(null)` on non-empty tree | Throws `NullPointerException` |
| `Graph` | `prim(start)` / `kruskal()` on directed graph | Throws `IllegalStateException` |
| `Graph` | Traversal / `dijkstra` / `prim` with unknown start vertex | Returns empty array |
| `Graph` | `shortestPath` with unknown or unreachable vertex | Returns empty array |
| `Graph` | `forEachDfs` / `forEachBfs` with `null` `action` on non-empty traversal | Throws `NullPointerException` |
| `Sorting` | `arr == null` or `arr.length <= 1` | No-op return |
| `Sorting` | Any `null` element when `arr.length > 1` | Throws `NullPointerException` |
| `Searching` | `linearSearch(null, x)` | Returns `-1` |
| `Searching` | `binarySearch(null, x)` or `binarySearch(arr, null)` | Returns `-1` |
| `Searching` | `binarySearch` comparing a `null` element in `arr` | Throws `NullPointerException` |

---

## Testing

All 7 packages include JUnit 5 test suites (53 tests total):

| Suite | Tests | Coverage |
|---|---|---|
| `linkedlist.LinkedListTest` | 8 | Empty, single, add/get/remove, bounds, null values, reverse/reuse, iterator, rotate, `toString` |
| `stack.StackTest` | 6 | Default & all 4 `LinkedList` implementations, null backing-list guard, LIFO, null values, clear, iterator |
| `queue.QueueTest` | 6 | Default & all 4 `LinkedList` implementations, null backing-list guard, FIFO, null values, clear, iterator |
| `tree.BinaryTreeTest` | 11 | Empty, single, insert left/right, null guards, Pre/In/Post DFS, BFS, `forEach*`, height, size |
| `graph.GraphTest` | 13 | Directed/undirected, weighted edges, remove edge/vertex, DFS/BFS, shortest path, Dijkstra, Prim, Kruskal, edge cases |
| `sorting.SortingTest` | 7 | All 6 sorts across null, empty, single, sorted, reversed, duplicates, negative/mixed ints, strings |
| `searching.SearchingTest` | 2 | Linear & binary search across null, empty, single, boundaries, misses, strings |

### Run Full Suite

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java stack\*.java queue\*.java tree\*.java graph\*.java sorting\*.java searching\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --scan-class-path
```

### Run a Single Test Class

```powershell
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class graph.GraphTest
```
