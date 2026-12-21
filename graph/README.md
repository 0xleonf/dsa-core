# graph

Standalone Java graph library using manual linked vertex/edge lists and array algorithms (no built-in `java.util` data structures).

## Files
- `Graph.java` — generic `Graph<T>` (directed or undirected, weighted)
- `GraphTest.java` — JUnit 5 tests

## Inner Types
- `Edge<T>` — `getTarget()`, `getWeight()`
- `Distance<T>` — `getVertex()`, `getDistance()` (returned by `dijkstra`)
- `MstEdge<T>` — `getFrom()`, `getTo()`, `getWeight()` (returned by `prim`, `kruskal`)

## API (`Graph<T>`)
| Method | Notes |
|---|---|
| `addVertex(T)` / `removeVertex(T)` | Removes vertex and incident edges |
| `addEdge(T, T)` / `addEdge(T, T, double)` / `removeEdge(T, T)` | Default weight `1.0` |
| `getVertices()` / `getEdges(T)` | Returns `Object[]` / `Edge<T>[]` |
| `hasVertex(T)` / `hasEdge(T, T)` | Membership checks |
| `vertexCount()` / `edgeCount()` / `isDirected()` | Graph metadata |
| `dfs(T)` / `dfsIterative(T)` / `forEachDfs(T, Consumer<T>)` | Depth-first traversal |
| `bfs(T)` / `forEachBfs(T, Consumer<T>)` | Breadth-first traversal |
| `shortestPath(T, T)` | Unweighted shortest path via BFS |
| `dijkstra(T)` | Weighted shortest distances, O(V²) |
| `prim(T)` | Minimum Spanning Tree (undirected only), O(V²) |
| `kruskal()` | MST via insertion sort + DSU (undirected only), O(E²) |

`prim` and `kruskal` throw `IllegalStateException` on directed graphs.

## Usage
```java
Graph<String> g = new Graph<>(false);
g.addEdge("A", "B", 2.0);
g.addEdge("B", "C", 1.0);
Graph.MstEdge<String>[] mst = g.kruskal();
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out graph\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class graph.GraphTest
```
