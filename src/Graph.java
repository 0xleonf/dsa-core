package com.dsa;

import java.util.*;
import java.util.function.Consumer;

public class Graph<T> {
    private final Map<T, Set<Edge<T>>> adj = new HashMap<>();
    private final boolean directed;

    public Graph() { this(false); }
    public Graph(boolean directed) { this.directed = directed; }

    public static class Edge<T> {
        final T target;
        final double weight;
        public Edge(T target, double weight) { this.target = target; this.weight = weight; }
        public T getTarget() { return target; }
        public double getWeight() { return weight; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Edge)) return false;
            Edge<?> edge = (Edge<?>) o;
            return Double.compare(edge.weight, weight) == 0 && Objects.equals(target, edge.target);
        }
        @Override public int hashCode() { return Objects.hash(target, weight); }
    }

    public void addVertex(T vertex) { adj.putIfAbsent(vertex, new HashSet<>()); }
    public void addEdge(T from, T to) { addEdge(from, to, 1.0); }
    public void addEdge(T from, T to, double weight) {
        addVertex(from); addVertex(to);
        adj.get(from).add(new Edge<>(to, weight));
        if (!directed) adj.get(to).add(new Edge<>(from, weight));
    }
    public void removeEdge(T from, T to) {
        Set<Edge<T>> edges = adj.get(from);
        if (edges != null) edges.removeIf(e -> e.target.equals(to));
        if (!directed) {
            Set<Edge<T>> rev = adj.get(to);
            if (rev != null) rev.removeIf(e -> e.target.equals(from));
        }
    }
    public void removeVertex(T vertex) {
        adj.remove(vertex);
        adj.values().forEach(e -> e.removeIf(edge -> edge.target.equals(vertex)));
    }
    public Set<T> getVertices() { return new HashSet<>(adj.keySet()); }
    public Set<Edge<T>> getEdges(T vertex) { return new HashSet<>(adj.getOrDefault(vertex, Collections.emptySet())); }
    public boolean hasVertex(T vertex) { return adj.containsKey(vertex); }
    public boolean hasEdge(T from, T to) {
        Set<Edge<T>> edges = adj.get(from);
        return edges != null && edges.stream().anyMatch(e -> e.target.equals(to));
    }
    public int vertexCount() { return adj.size(); }
    public int edgeCount() {
        int count = 0;
        for (Set<Edge<T>> edges : adj.values()) count += edges.size();
        return directed ? count : count / 2;
    }
    public boolean isDirected() { return directed; }

    public List<T> dfs(T start) {
        List<T> result = new ArrayList<>();
        Set<T> visited = new HashSet<>();
        dfs(start, visited, result);
        return result;
    }
    private void dfs(T vertex, Set<T> visited, List<T> result) {
        if (!visited.add(vertex)) return;
        result.add(vertex);
        for (Edge<T> edge : adj.getOrDefault(vertex, Collections.emptySet())) dfs(edge.target, visited, result);
    }

    public List<T> dfsIterative(T start) {
        List<T> result = new ArrayList<>();
        Set<T> visited = new HashSet<>();
        Deque<T> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            T v = stack.pop();
            if (visited.add(v)) {
                result.add(v);
                for (Edge<T> edge : adj.getOrDefault(v, Collections.emptySet()))
                    if (!visited.contains(edge.target)) stack.push(edge.target);
            }
        }
        return result;
    }

    public List<T> bfs(T start) {
        List<T> result = new ArrayList<>();
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new ArrayDeque<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            T v = queue.poll();
            result.add(v);
            for (Edge<T> edge : adj.getOrDefault(v, Collections.emptySet()))
                if (visited.add(edge.target)) queue.add(edge.target);
        }
        return result;
    }

    public void forEachDfs(T start, Consumer<T> action) {
        Set<T> visited = new HashSet<>();
        forEachDfs(start, visited, action);
    }
    private void forEachDfs(T vertex, Set<T> visited, Consumer<T> action) {
        if (!visited.add(vertex)) return;
        action.accept(vertex);
        for (Edge<T> edge : adj.getOrDefault(vertex, Collections.emptySet())) forEachDfs(edge.target, visited, action);
    }

    public void forEachBfs(T start, Consumer<T> action) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new ArrayDeque<>();
        queue.add(start); visited.add(start);
        while (!queue.isEmpty()) {
            T v = queue.poll(); action.accept(v);
            for (Edge<T> edge : adj.getOrDefault(v, Collections.emptySet()))
                if (visited.add(edge.target)) queue.add(edge.target);
        }
    }

    public List<T> shortestPath(T from, T to) {
        if (!hasVertex(from) || !hasVertex(to)) return Collections.emptyList();
        Map<T, T> parent = new HashMap<>();
        Queue<T> queue = new ArrayDeque<>();
        queue.add(from); parent.put(from, null);
        while (!queue.isEmpty()) {
            T v = queue.poll();
            if (v.equals(to)) break;
            for (Edge<T> edge : adj.getOrDefault(v, Collections.emptySet()))
                if (!parent.containsKey(edge.target)) { parent.put(edge.target, v); queue.add(edge.target); }
        }
        if (!parent.containsKey(to)) return Collections.emptyList();
        List<T> path = new ArrayList<>();
        for (T v = to; v != null; v = parent.get(v)) path.add(v);
        Collections.reverse(path);
        return path;
    }

    public Map<T, Double> dijkstra(T start) {
        Map<T, Double> dist = new HashMap<>();
        PriorityQueue<NodeDist<T>> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.dist));
        for (T v : adj.keySet()) dist.put(v, Double.POSITIVE_INFINITY);
        dist.put(start, 0.0); pq.add(new NodeDist<>(start, 0.0));
        while (!pq.isEmpty()) {
            NodeDist<T> nd = pq.poll();
            if (nd.dist > dist.get(nd.vertex)) continue;
            for (Edge<T> edge : adj.getOrDefault(nd.vertex, Collections.emptySet())) {
                double alt = nd.dist + edge.weight;
                if (alt < dist.get(edge.target)) {
                    dist.put(edge.target, alt);
                    pq.add(new NodeDist<>(edge.target, alt));
                }
            }
        }
        return dist;
    }

    private static class NodeDist<T> { final T vertex; final double dist; NodeDist(T v, double d) { vertex = v; dist = d; } }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(directed ? "Directed Graph" : "Undirected Graph").append("\n");
        for (Map.Entry<T, Set<Edge<T>>> e : adj.entrySet()) {
            sb.append(e.getKey()).append(" -> ");
            for (Edge<T> edge : e.getValue())
                sb.append(edge.target).append(edge.weight != 1.0 ? "(" + edge.weight + ")" : "").append(" ");
            sb.append("\n");
        }
        return sb.toString();
    }
}