package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    @Test void testUndirectedGraph() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.addEdge("A", "C");
        assertEquals(3, g.vertexCount());
        assertEquals(3, g.edgeCount());
        assertTrue(g.hasEdge("A", "B"));
        assertTrue(g.hasEdge("B", "A"));
    }

    @Test void testDirectedGraph() {
        Graph<String> g = new Graph<>(true);
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        assertEquals(3, g.vertexCount());
        assertEquals(2, g.edgeCount());
        assertTrue(g.hasEdge("A", "B"));
        assertFalse(g.hasEdge("B", "A"));
    }

    @Test void testWeightedEdges() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B", 2.5);
        g.addEdge("B", "C", 1.0);
        Graph.Edge<String>[] edges = g.getEdges("A");
        assertEquals(1, edges.length);
        assertEquals(2.5, edges[0].getWeight());
    }

    @Test void testRemoveEdge() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.removeEdge("A", "B");
        assertFalse(g.hasEdge("A", "B"));
        assertFalse(g.hasEdge("B", "A"));
        assertEquals(1, g.edgeCount());
    }

    @Test void testRemoveVertex() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.removeVertex("B");
        assertEquals(2, g.vertexCount());
        assertEquals(0, g.edgeCount());
        assertFalse(g.hasVertex("B"));
    }

    @Test void testDfs() {
        Object[] dfs = buildSampleGraph().dfs(1);
        assertEquals(5, dfs.length);
        for (int i = 1; i <= 5; i++) assertTrue(contains(dfs, i));
    }

    @Test void testDfsIterative() {
        Object[] dfs = buildSampleGraph().dfsIterative(1);
        assertEquals(5, dfs.length);
        for (int i = 1; i <= 5; i++) assertTrue(contains(dfs, i));
    }

    @Test void testBfs() {
        Object[] bfs = buildSampleGraph().bfs(1);
        assertEquals(1, bfs[0]);
        assertEquals(5, bfs.length);
        for (int i = 1; i <= 5; i++) assertTrue(contains(bfs, i));
    }

    @Test void testShortestPath() {
        Graph<Integer> g = buildSampleGraph();
        Object[] path = g.shortestPath(1, 5);
        assertEquals(3, path.length);
        assertEquals(1, path[0]);
        assertEquals(5, path[2]);
        assertTrue(g.hasEdge((Integer) path[0], (Integer) path[1]));
        assertTrue(g.hasEdge((Integer) path[1], (Integer) path[2]));
        assertArrayEquals(new Object[]{}, g.shortestPath(1, 99));
    }

    @Test void testDijkstra() {
        Graph<String> g = new Graph<>(true);
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 2);
        g.addEdge("B", "C", 5);
        g.addEdge("B", "D", 10);
        g.addEdge("C", "D", 3);
        Graph.Distance<String>[] dist = g.dijkstra("A");
        assertEquals(0.0, findDist(dist, "A"));
        assertEquals(2.0, findDist(dist, "C"));
        assertEquals(4.0, findDist(dist, "B"));
        assertEquals(5.0, findDist(dist, "D"));
    }

    @Test void testForEachDfsAndBfs() {
        Graph<Integer> g = buildSampleGraph();
        Object[] dfs = new Object[5];
        int[] i = {0};
        g.forEachDfs(1, v -> dfs[i[0]++] = v);
        for (int v = 1; v <= 5; v++) assertTrue(contains(dfs, v));

        Object[] bfs = new Object[5];
        int[] j = {0};
        g.forEachBfs(1, v -> bfs[j[0]++] = v);
        assertEquals(1, bfs[0]);
        for (int v = 1; v <= 5; v++) assertTrue(contains(bfs, v));
    }

    @Test void testPrimAndKruskal() {
        Graph<String> g = buildWeightedGraph();
        Graph.MstEdge<String>[] prim = g.prim("A");
        Graph.MstEdge<String>[] kruskal = g.kruskal();
        assertEquals(3, prim.length);
        assertEquals(3, kruskal.length);
        assertEquals(6.0, totalWeight(prim));
        assertEquals(6.0, totalWeight(kruskal));
    }

    @Test void testMstEdgeCases() {
        Graph<String> directed = new Graph<>(true);
        directed.addEdge("A", "B", 1);
        assertThrows(IllegalStateException.class, () -> directed.prim("A"));
        assertThrows(IllegalStateException.class, directed::kruskal);

        Graph<String> empty = new Graph<>(false);
        assertEquals(0, empty.prim("A").length);
        assertEquals(0, empty.kruskal().length);

        empty.addVertex("A");
        assertEquals(0, empty.prim("A").length);
        assertEquals(0, empty.kruskal().length);
    }

    private Graph<String> buildWeightedGraph() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 2);
        g.addEdge("B", "C", 1);
        g.addEdge("B", "D", 5);
        g.addEdge("C", "D", 3);
        return g;
    }

    private double totalWeight(Graph.MstEdge<String>[] edges) {
        double sum = 0.0;
        for (Graph.MstEdge<String> e : edges) sum += e.getWeight();
        return sum;
    }

    private Graph<Integer> buildSampleGraph() {
        Graph<Integer> g = new Graph<>(false);
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(2, 5);
        g.addEdge(3, 5);
        return g;
    }

    private boolean contains(Object[] arr, Object target) {
        for (Object o : arr) if (o.equals(target)) return true;
        return false;
    }

    private double findDist(Graph.Distance<String>[] arr, String vertex) {
        for (Graph.Distance<String> d : arr) if (d.getVertex().equals(vertex)) return d.getDistance();
        fail("Vertex not found: " + vertex);
        return -1;
    }
}
