# `graph`

Standalone Java weighted graph library implemented using manual singly linked vertex lists, per-vertex singly linked adjacency edge lists, and array-based algorithms (no built-in `java.util` collection types).

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `Graph.java` | Generic `Graph<T>` (directed or undirected, weighted) and inner types `Edge<T>`, `Distance<T>`, `MstEdge<T>` |
| `GraphTest.java` | JUnit 5 test suite |

---

## API Documentation

### Class `graph.Graph<T>`

```java
public class Graph<T>
```

#### Constructors

| Signature | Parameters | Description |
|---|---|---|
| `public Graph()` | — | Creates an empty undirected weighted graph (`directed = false`). |
| `public Graph(boolean directed)` | `directed` — `true` for directed, `false` for undirected | Creates an empty directed or undirected weighted graph. |

#### Methods

| Signature | Parameters | Returns | Time | Description | Throws |
|---|---|---|---|---|---|
| `public void addVertex(T vertex)` | `vertex` — vertex value (may be `null`) | `void` | O(V) | Adds `vertex` to the graph. No-op if it already exists. | — |
| `public void addEdge(T from, T to)` | `from`, `to` — endpoint vertices | `void` | O(V + deg) | Adds an edge with default weight `1.0`. Auto-creates missing vertices. | — |
| `public void addEdge(T from, T to, double weight)` | `from`, `to` — endpoint vertices; `weight` — edge weight | `void` | O(V + deg) | Adds a weighted edge (both directions if undirected). Deduplicates identical `(target, weight)` edges. Auto-creates missing vertices. | — |
| `public void removeEdge(T from, T to)` | `from`, `to` — endpoint vertices | `void` | O(V + deg) | Removes all edges from `from` to `to` (both directions if undirected). | — |
| `public void removeVertex(T vertex)` | `vertex` — vertex to remove | `void` | O(V + E) | Removes `vertex` and all incident incoming/outgoing edges. | — |
| `public Object[] getVertices()` | — | `Object[]` | O(V) | Returns a snapshot array of all vertices. | — |
| `public Edge<T>[] getEdges(T vertex)` | `vertex` — source vertex | `Edge<T>[]` | O(V + deg) | Returns outgoing edges from `vertex`, or an empty array if absent. | — |
| `public boolean hasVertex(T vertex)` | `vertex` — vertex to check | `boolean` | O(V) | Returns `true` if `vertex` exists in the graph. | — |
| `public boolean hasEdge(T from, T to)` | `from`, `to` — endpoint vertices | `boolean` | O(V + deg) | Returns `true` if an edge exists from `from` to `to`. | — |
| `public int vertexCount()` | — | `int` | O(1) | Returns the number of vertices. | — |
| `public int edgeCount()` | — | `int` | O(V) | Returns the number of edges (undirected edges counted once). | — |
| `public boolean isDirected()` | — | `boolean` | O(1) | Returns `true` if the graph is directed. | — |
| `public Object[] dfs(T start)` | `start` — starting vertex | `Object[]` | O(V² + E) | Recursive depth-first traversal from `start`. Returns empty array if `start` is absent. | — |
| `public Object[] dfsIterative(T start)` | `start` — starting vertex | `Object[]` | O(V² + E) | Iterative depth-first traversal using an array stack. Returns empty array if `start` is absent. | — |
| `public Object[] bfs(T start)` | `start` — starting vertex | `Object[]` | O(V² + E) | Breadth-first traversal using an array queue. Returns empty array if `start` is absent. | — |
| `public void forEachDfs(T start, Consumer<T> action)` | `start` — starting vertex; `action` — callback | `void` | O(V² + E) | Runs `dfs(start)` and passes each visited vertex to `action`. | `NullPointerException` if `action` is `null` and traversal is non-empty |
| `public void forEachBfs(T start, Consumer<T> action)` | `start` — starting vertex; `action` — callback | `void` | O(V² + E) | Runs `bfs(start)` and passes each visited vertex to `action`. | `NullPointerException` if `action` is `null` and traversal is non-empty |
| `public Object[] shortestPath(T from, T to)` | `from` — source; `to` — destination | `Object[]` | O(V² + E) | Unweighted shortest path via BFS. Returns empty array if either vertex is absent or unreachable. | — |
| `public Distance<T>[] dijkstra(T start)` | `start` — source vertex | `Distance<T>[]` | O(V² + E) | Weighted shortest distances assuming non-negative weights. Unreachable vertices have `Double.POSITIVE_INFINITY`. Returns empty array if `start` is absent. | — |
| `public MstEdge<T>[] prim(T start)` | `start` — starting vertex | `MstEdge<T>[]` | O(V² + E) | Minimum Spanning Tree edges for the reachable component from `start` (undirected only). Returns empty array if `start` is absent or `vertexCount <= 1`. | `IllegalStateException` if graph is directed |
| `public MstEdge<T>[] kruskal()` | — | `MstEdge<T>[]` | O(E²) | Minimum Spanning Tree via insertion sort + Disjoint Set Union with path halving & union by rank (undirected only). Returns empty array if `vertexCount <= 1`. | `IllegalStateException` if graph is directed |
| `public String toString()` | — | `String` | O(V + E) | Returns a human-readable adjacency list representation (prints weights only when `!= 1.0`). | — |

*Complexity reflects linear vertex-index lookups (`indexOf`) used in place of `HashMap`.*

---

### Inner Types

#### `graph.Graph.Edge<T>`

```java
public static class Edge<T>
```

| Member | Signature | Description |
|---|---|---|
| Constructor | `public Edge(T target, double weight)` | Creates an edge pointing to `target` with `weight`. |
| Method | `public T getTarget()` | Returns the target vertex. |
| Method | `public double getWeight()` | Returns the edge weight. |
| Method | `public boolean equals(Object o)` | Compares `target` (via `Objects.equals`) and `weight` (via `Double.compare`). |
| Method | `public int hashCode()` | Computes hash from `target` and `weight`. |

#### `graph.Graph.Distance<T>`

```java
public static class Distance<T>
```

| Member | Signature | Description |
|---|---|---|
| Constructor | `public Distance(T vertex, double distance)` | Creates a vertex-distance pair. |
| Method | `public T getVertex()` | Returns the vertex. |
| Method | `public double getDistance()` | Returns the shortest distance from the source (`Double.POSITIVE_INFINITY` if unreachable). |

#### `graph.Graph.MstEdge<T>`

```java
public static class MstEdge<T>
```

| Member | Signature | Description |
|---|---|---|
| Constructor | `public MstEdge(T from, T to, double weight)` | Creates an MST edge record. |
| Method | `public T getFrom()` | Returns one endpoint of the edge. |
| Method | `public T getTo()` | Returns the other endpoint of the edge. |
| Method | `public double getWeight()` | Returns the edge weight. |
| Method | `public String toString()` | Formats as `"<from> - <to> (<weight>)"`. |

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `prim(start)` / `kruskal()` on a directed graph | Throws `IllegalStateException` |
| `dfs` / `dfsIterative` / `bfs` / `dijkstra` / `prim` with unknown `start` | Returns empty array |
| `shortestPath(from, to)` with unknown or unreachable vertex | Returns empty array |
| `getEdges(vertex)` with unknown vertex | Returns empty `Edge[0]` |
| `forEachDfs` / `forEachBfs` with `null` `action` on non-empty traversal | Throws `NullPointerException` |
| `null` vertices | Supported (`Objects.equals`) |

---

## Usage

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

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out graph\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class graph.GraphTest
```
