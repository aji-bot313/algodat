package algodat.graph;

public class CycleDetection {
    public static boolean hasCycleDirected(Graph g) {
        int[] c = new int[g.getVertices()];
        for (int i = 0; i < g.getVertices(); i++) {
            if (c[i] == 0 && dfs(g, i, c)) {
                return true;
            }
        }
        return false;
    }

    static boolean dfs(Graph g, int u, int[] c) {
        c[u] = 1;
        for (Edge e : g.getNeighbors(u)) {
            if (c[e.dest] == 1) {
                return true;
            }
            if (c[e.dest] == 0 && dfs(g, e.dest, c)) {
                return true;
            }
        }
        c[u] = 2;
        return false;
    }

    public static boolean hasCycleUndirected(Graph g) {
        boolean[] v = new boolean[g.getVertices()];
        for (int i = 0; i < g.getVertices(); i++) {
            if (!v[i] && dfsU(g, i, -1, v)) {
                return true;
            }
        }
        return false;
    }

    static boolean dfsU(Graph g, int u, int p, boolean[] v) {
        v[u] = true;
        boolean parentSkipped = false;
        for (Edge e : g.getNeighbors(u)) {
            if (e.dest == u) {
                return true;
            }
            if (e.dest == p && !parentSkipped) {
                parentSkipped = true;
                continue;
            }
            if (v[e.dest]) {
                return true;
            }
            if (dfsU(g, e.dest, u, v)) {
                return true;
            }
        }
        return false;
    }
}
