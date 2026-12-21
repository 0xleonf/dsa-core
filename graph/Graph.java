package graph;

import java.util.Objects;
import java.util.function.Consumer;

public class Graph<T> {
    private static class Vertex<T> {
        final T value;
        Edge<T> edges;
        int edgeCount;
        Vertex<T> next;

        Vertex(T value, Vertex<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    public static class Edge<T> {
        final T target;
        final double weight;
        Edge<T> next;

        public Edge(T target, double weight) { this(target, weight, null); }
        Edge(T target, double weight, Edge<T> next) {
            this.target = target;
            this.weight = weight;
            this.next = next;
        }

        public T getTarget() { return target; }
        public double getWeight() { return weight; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Edge<?> edge)) return false;
            return Double.compare(edge.weight, weight) == 0 && Objects.equals(target, edge.target);
        }

        @Override
        public int hashCode() { return Objects.hash(target, weight); }
    }

    public static class Distance<T> {
        private final T vertex;
        private final double distance;

        public Distance(T vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        public T getVertex() { return vertex; }
        public double getDistance() { return distance; }
    }

    public static class MstEdge<T> {
        private final T from;
        private final T to;
        private final double weight;

        public MstEdge(T from, T to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        public T getFrom() { return from; }
        public T getTo() { return to; }
        public double getWeight() { return weight; }

        @Override
        public String toString() { return from + " - " + to + " (" + weight + ")"; }
    }

    private Vertex<T> head;
    private int vertexCount;
    private final boolean directed;

    public Graph() { this(false); }
    public Graph(boolean directed) { this.directed = directed; }

    public void addVertex(T vertex) {
        if (findVertex(vertex) != null) return;
        head = new Vertex<>(vertex, head);
        vertexCount++;
    }

    public void addEdge(T from, T to) { addEdge(from, to, 1.0); }

    public void addEdge(T from, T to, double weight) {
        addVertex(from);
        addVertex(to);
        addDirectedEdge(findVertex(from), to, weight);
        if (!directed) addDirectedEdge(findVertex(to), from, weight);
    }

    private void addDirectedEdge(Vertex<T> from, T to, double weight) {
        for (Edge<T> e = from.edges; e != null; e = e.next) {
            if (Objects.equals(e.target, to) && Double.compare(e.weight, weight) == 0) return;
        }
        from.edges = new Edge<>(to, weight, from.edges);
        from.edgeCount++;
    }

    public void removeEdge(T from, T to) {
        removeDirectedEdges(findVertex(from), to);
        if (!directed) removeDirectedEdges(findVertex(to), from);
    }

    private void removeDirectedEdges(Vertex<T> from, T to) {
        if (from == null) return;
        Edge<T> prev = null;
        Edge<T> cur = from.edges;
        while (cur != null) {
            if (Objects.equals(cur.target, to)) {
                if (prev == null) from.edges = cur.next;
                else prev.next = cur.next;
                from.edgeCount--;
            } else {
                prev = cur;
            }
            cur = cur.next;
        }
    }

    public void removeVertex(T vertex) {
        Vertex<T> prev = null;
        Vertex<T> cur = head;
        while (cur != null) {
            if (Objects.equals(cur.value, vertex)) {
                if (prev == null) head = cur.next;
                else prev.next = cur.next;
                vertexCount--;
                break;
            }
            prev = cur;
            cur = cur.next;
        }
        for (Vertex<T> v = head; v != null; v = v.next) {
            removeDirectedEdges(v, vertex);
        }
    }

    public Object[] getVertices() {
        Object[] result = new Object[vertexCount];
        int i = 0;
        for (Vertex<T> v = head; v != null; v = v.next) result[i++] = v.value;
        return result;
    }

    @SuppressWarnings("unchecked")
    public Edge<T>[] getEdges(T vertex) {
        Vertex<T> v = findVertex(vertex);
        if (v == null) return new Edge[0];
        Edge<T>[] result = new Edge[v.edgeCount];
        int i = 0;
        for (Edge<T> e = v.edges; e != null; e = e.next) result[i++] = e;
        return result;
    }

    public boolean hasVertex(T vertex) { return findVertex(vertex) != null; }

    public boolean hasEdge(T from, T to) {
        Vertex<T> v = findVertex(from);
        if (v == null) return false;
        for (Edge<T> e = v.edges; e != null; e = e.next) {
            if (Objects.equals(e.target, to)) return true;
        }
        return false;
    }

    public int vertexCount() { return vertexCount; }

    public int edgeCount() {
        int count = 0;
        for (Vertex<T> v = head; v != null; v = v.next) count += v.edgeCount;
        return directed ? count : count / 2;
    }

    public boolean isDirected() { return directed; }

    public Object[] dfs(T start) {
        Vertex<T>[] verts = indexVertices();
        int startIdx = indexOf(verts, start);
        if (startIdx < 0) return new Object[0];
        boolean[] visited = new boolean[verts.length];
        Object[] buf = new Object[verts.length];
        int[] len = {0};
        dfs(verts, startIdx, visited, buf, len);
        return trim(buf, len[0]);
    }

    private void dfs(Vertex<T>[] verts, int idx, boolean[] visited, Object[] buf, int[] len) {
        if (visited[idx]) return;
        visited[idx] = true;
        buf[len[0]++] = verts[idx].value;
        for (Edge<T> e = verts[idx].edges; e != null; e = e.next) {
            int nextIdx = indexOf(verts, e.target);
            if (nextIdx >= 0) dfs(verts, nextIdx, visited, buf, len);
        }
    }

    public Object[] dfsIterative(T start) {
        Vertex<T>[] verts = indexVertices();
        int startIdx = indexOf(verts, start);
        if (startIdx < 0) return new Object[0];
        boolean[] visited = new boolean[verts.length];
        Object[] buf = new Object[verts.length];
        int[] stack = new int[verts.length * Math.max(1, edgeCount() + 1)];
        int top = 0, len = 0;
        stack[top++] = startIdx;
        while (top > 0) {
            int idx = stack[--top];
            if (visited[idx]) continue;
            visited[idx] = true;
            buf[len++] = verts[idx].value;
            for (Edge<T> e = verts[idx].edges; e != null; e = e.next) {
                int nextIdx = indexOf(verts, e.target);
                if (nextIdx >= 0 && !visited[nextIdx]) stack[top++] = nextIdx;
            }
        }
        return trim(buf, len);
    }

    public Object[] bfs(T start) {
        Vertex<T>[] verts = indexVertices();
        int startIdx = indexOf(verts, start);
        if (startIdx < 0) return new Object[0];
        boolean[] visited = new boolean[verts.length];
        Object[] buf = new Object[verts.length];
        int[] queue = new int[verts.length];
        int qHead = 0, qTail = 0, len = 0;
        visited[startIdx] = true;
        queue[qTail++] = startIdx;
        while (qHead < qTail) {
            int idx = queue[qHead++];
            buf[len++] = verts[idx].value;
            for (Edge<T> e = verts[idx].edges; e != null; e = e.next) {
                int nextIdx = indexOf(verts, e.target);
                if (nextIdx >= 0 && !visited[nextIdx]) {
                    visited[nextIdx] = true;
                    queue[qTail++] = nextIdx;
                }
            }
        }
        return trim(buf, len);
    }

    @SuppressWarnings("unchecked")
    public void forEachDfs(T start, Consumer<T> action) {
        Object[] order = dfs(start);
        for (Object v : order) action.accept((T) v);
    }

    @SuppressWarnings("unchecked")
    public void forEachBfs(T start, Consumer<T> action) {
        Object[] order = bfs(start);
        for (Object v : order) action.accept((T) v);
    }

    public Object[] shortestPath(T from, T to) {
        Vertex<T>[] verts = indexVertices();
        int startIdx = indexOf(verts, from);
        int endIdx = indexOf(verts, to);
        if (startIdx < 0 || endIdx < 0) return new Object[0];
        boolean[] visited = new boolean[verts.length];
        int[] parent = new int[verts.length];
        for (int i = 0; i < parent.length; i++) parent[i] = -1;
        int[] queue = new int[verts.length];
        int qHead = 0, qTail = 0;
        visited[startIdx] = true;
        queue[qTail++] = startIdx;
        while (qHead < qTail) {
            int idx = queue[qHead++];
            if (idx == endIdx) break;
            for (Edge<T> e = verts[idx].edges; e != null; e = e.next) {
                int nextIdx = indexOf(verts, e.target);
                if (nextIdx >= 0 && !visited[nextIdx]) {
                    visited[nextIdx] = true;
                    parent[nextIdx] = idx;
                    queue[qTail++] = nextIdx;
                }
            }
        }
        if (!visited[endIdx]) return new Object[0];
        int pathLen = 0;
        for (int cur = endIdx; cur != -1; cur = parent[cur]) pathLen++;
        Object[] path = new Object[pathLen];
        int pos = pathLen - 1;
        for (int cur = endIdx; cur != -1; cur = parent[cur]) path[pos--] = verts[cur].value;
        return path;
    }

    @SuppressWarnings("unchecked")
    public Distance<T>[] dijkstra(T start) {
        Vertex<T>[] verts = indexVertices();
        int n = verts.length;
        int startIdx = indexOf(verts, start);
        if (startIdx < 0) return new Distance[0];
        double[] dist = new double[n];
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) dist[i] = Double.POSITIVE_INFINITY;
        dist[startIdx] = 0.0;
        for (int step = 0; step < n; step++) {
            int u = -1;
            double best = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && dist[i] < best) {
                    best = dist[i];
                    u = i;
                }
            }
            if (u == -1) break;
            visited[u] = true;
            for (Edge<T> e = verts[u].edges; e != null; e = e.next) {
                int v = indexOf(verts, e.target);
                if (v >= 0 && !visited[v]) {
                    double alt = dist[u] + e.weight;
                    if (alt < dist[v]) dist[v] = alt;
                }
            }
        }
        Distance<T>[] result = new Distance[n];
        for (int i = 0; i < n; i++) result[i] = new Distance<>(verts[i].value, dist[i]);
        return result;
    }

    @SuppressWarnings("unchecked")
    public MstEdge<T>[] prim(T start) {
        if (directed) throw new IllegalStateException("Prim requires an undirected graph");
        Vertex<T>[] verts = indexVertices();
        int n = verts.length;
        int startIdx = indexOf(verts, start);
        if (startIdx < 0 || n <= 1) return new MstEdge[0];

        boolean[] inMst = new boolean[n];
        double[] key = new double[n];
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            key[i] = Double.POSITIVE_INFINITY;
            parent[i] = -1;
        }
        key[startIdx] = 0.0;

        MstEdge<T>[] buf = new MstEdge[n - 1];
        int count = 0;

        for (int step = 0; step < n; step++) {
            int u = -1;
            double best = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++) {
                if (!inMst[i] && key[i] < best) {
                    best = key[i];
                    u = i;
                }
            }
            if (u == -1) break;
            inMst[u] = true;
            if (parent[u] != -1) {
                buf[count++] = new MstEdge<>(verts[parent[u]].value, verts[u].value, key[u]);
            }
            for (Edge<T> e = verts[u].edges; e != null; e = e.next) {
                int v = indexOf(verts, e.target);
                if (v >= 0 && !inMst[v] && e.weight < key[v]) {
                    key[v] = e.weight;
                    parent[v] = u;
                }
            }
        }

        MstEdge<T>[] result = new MstEdge[count];
        for (int i = 0; i < count; i++) result[i] = buf[i];
        return result;
    }

    @SuppressWarnings("unchecked")
    public MstEdge<T>[] kruskal() {
        if (directed) throw new IllegalStateException("Kruskal requires an undirected graph");
        Vertex<T>[] verts = indexVertices();
        int n = verts.length;
        if (n <= 1) return new MstEdge[0];

        int maxEdges = edgeCount();
        int[] uArr = new int[maxEdges];
        int[] vArr = new int[maxEdges];
        double[] wArr = new double[maxEdges];
        int m = 0;
        for (int i = 0; i < n; i++) {
            for (Edge<T> e = verts[i].edges; e != null; e = e.next) {
                int j = indexOf(verts, e.target);
                if (j > i) {
                    uArr[m] = i;
                    vArr[m] = j;
                    wArr[m] = e.weight;
                    m++;
                }
            }
        }

        // insertion sort by weight
        for (int i = 1; i < m; i++) {
            int cu = uArr[i], cv = vArr[i];
            double cw = wArr[i];
            int j = i - 1;
            while (j >= 0 && wArr[j] > cw) {
                uArr[j + 1] = uArr[j];
                vArr[j + 1] = vArr[j];
                wArr[j + 1] = wArr[j];
                j--;
            }
            uArr[j + 1] = cu;
            vArr[j + 1] = cv;
            wArr[j + 1] = cw;
        }

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        MstEdge<T>[] buf = new MstEdge[n - 1];
        int count = 0;
        for (int i = 0; i < m && count < n - 1; i++) {
            int ru = find(parent, uArr[i]);
            int rv = find(parent, vArr[i]);
            if (ru != rv) {
                if (rank[ru] < rank[rv]) parent[ru] = rv;
                else if (rank[ru] > rank[rv]) parent[rv] = ru;
                else { parent[rv] = ru; rank[ru]++; }
                buf[count++] = new MstEdge<>(verts[uArr[i]].value, verts[vArr[i]].value, wArr[i]);
            }
        }

        MstEdge<T>[] result = new MstEdge[count];
        for (int i = 0; i < count; i++) result[i] = buf[i];
        return result;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(directed ? "Directed Graph" : "Undirected Graph").append("\n");
        for (Vertex<T> v = head; v != null; v = v.next) {
            sb.append(v.value).append(" -> ");
            for (Edge<T> e = v.edges; e != null; e = e.next) {
                sb.append(e.target).append(e.weight != 1.0 ? "(" + e.weight + ")" : "").append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    private Vertex<T> findVertex(T value) {
        for (Vertex<T> v = head; v != null; v = v.next) {
            if (Objects.equals(v.value, value)) return v;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private Vertex<T>[] indexVertices() {
        Vertex<T>[] verts = new Vertex[vertexCount];
        int i = 0;
        for (Vertex<T> v = head; v != null; v = v.next) verts[i++] = v;
        return verts;
    }

    private int indexOf(Vertex<T>[] verts, T value) {
        for (int i = 0; i < verts.length; i++) {
            if (Objects.equals(verts[i].value, value)) return i;
        }
        return -1;
    }

    private Object[] trim(Object[] buf, int len) {
        Object[] out = new Object[len];
        for (int i = 0; i < len; i++) out[i] = buf[i];
        return out;
    }
}
