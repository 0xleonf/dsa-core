# dsa-core

Standalone Java data structures and algorithms library implemented from scratch without built-in `java.util` collection classes (`List`, `ArrayList`, `LinkedList`, `Map`, `Set`, `Queue`, `Deque`, `PriorityQueue`).

## Packages

| Directory | Contents | Docs |
|---|---|---|
| `linkedlist/` | `SinglyLinkedList`, `DoublyLinkedList`, `CircularSinglyLinkedList`, `CircularDoublyLinkedList` | [linkedlist/README.md](linkedlist/README.md) |
| `tree/` | `BinaryTree` (Pre/In/Post-order DFS, BFS, height, size) | [tree/README.md](tree/README.md) |
| `graph/` | `Graph` (directed/undirected, weighted, DFS, BFS, shortest path, Dijkstra, Prim, Kruskal) | [graph/README.md](graph/README.md) |
| `sorting/` | `Sorting` (bubble, insertion, selection, shell, merge, quick sort) | [sorting/README.md](sorting/README.md) |
| `searching/` | `Searching` (linear search, binary search) | [searching/README.md](searching/README.md) |

## Requirements

- Java 17+ (`javac`, `java`)
- Optional for running tests: `junit-platform-console-standalone-1.10.2.jar` placed in `lib/`

## Compile as a Library

Compile only the library source files (excluding `*Test.java`) into `out/`:

```powershell
javac -d out (Get-ChildItem linkedlist,tree,graph,sorting,searching -Filter *.java | Where-Object { $_.Name -notlike '*Test.java' }).FullName
```

Use it from your own class:

```powershell
javac -cp out Main.java
java -cp ".;out" Main
```

## Usage Examples

### Linked List
```java
import linkedlist.DoublyLinkedList;
import linkedlist.LinkedList;

LinkedList<Integer> list = new DoublyLinkedList<>();
list.addFirst(1);
list.addLast(3);
list.addAt(1, 2);
list.reverse();
Object[] values = list.toArray(); // [3, 2, 1]
```

### Binary Tree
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

### Graph
```java
import graph.Graph;

Graph<String> g = new Graph<>(false);
g.addEdge("A", "B", 4);
g.addEdge("A", "C", 2);
g.addEdge("B", "C", 1);
g.addEdge("C", "D", 3);

Object[] path = g.shortestPath("A", "D");
Graph.Distance<String>[] dist = g.dijkstra("A");
Graph.MstEdge<String>[] mstPrim = g.prim("A");
Graph.MstEdge<String>[] mstKruskal = g.kruskal();
```

### Sorting & Searching
```java
import sorting.Sorting;
import searching.Searching;

Integer[] arr = {64, 25, 12, 22, 11};
Sorting.mergeSort(arr);                  // [11, 12, 22, 25, 64]
int idx = Searching.binarySearch(arr, 22); // 2
```

## Running All Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java tree\*.java graph\*.java sorting\*.java searching\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --scan-class-path
```

To run a single test class, replace `--scan-class-path` with `--select-class <package>.<TestClass>` (e.g., `--select-class graph.GraphTest`).
