package com.dsa;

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
        Graph.Edge<String> e = g.getEdges("A").iterator().next();
        assertEquals(2.5, e.getWeight());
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
        Graph<Integer> g = buildSampleGraph();
        List<Integer> dfs = g.dfs(1);
        assertTrue(dfs.containsAll(List.of(1,2,3,4,5)));
        assertEquals(5, dfs.size());
    }

    @Test void testDfsIterative() {
        Graph<Integer> g = buildSampleGraph();
        List<Integer> dfs = g.dfsIterative(1);
        assertTrue(dfs.containsAll(List.of(1,2,3,4,5)));
    }

    @Test void testBfs() {
        Graph<Integer> g = buildSampleGraph();
        List<Integer> bfs = g.bfs(1);
        assertEquals(1, bfs.get(0));
        assertTrue(bfs.containsAll(List.of(1,2,3,4,5)));
    }

    @Test void testShortestPath() {
        Graph<Integer> g = buildSampleGraph();
        List<Integer> path = g.shortestPath(1, 5);
        assertEquals(List.of(1, 2, 5), path);
    }

    @Test void testDijkstra() {
        Graph<String> g = new Graph<>(true);
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 2);
        g.addEdge("B", "C", 5);
        g.addEdge("B", "D", 10);
        g.addEdge("C", "D", 3);
        Map<String, Double> dist = g.dijkstra("A");
        assertEquals(0.0, dist.get("A"));
        assertEquals(6.0, dist.get("D"));
        assertEquals(2.0, dist.get("C"));
    }

    @Test void testForEachDfs() {
        Graph<Integer> g = buildSampleGraph();
        List<Integer> result = new java.util.ArrayList<>();
        g.forEachDfs(1, result::add);
        assertTrue(result.containsAll(List.of(1,2,3,4,5)));
    }

    @Test void testForEachBfs() {
        Graph<Integer> g = buildSampleGraph();
        List<Integer> result = new java.util.ArrayList<>();
        g.forEachBfs(1, result::add);
        assertEquals(1, result.get(0));
        assertTrue(result.containsAll(List.of(1,2,3,4,5)));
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
}