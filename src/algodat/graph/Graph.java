package algodat.graph;

import java.util.*;

public class Graph {
    boolean dir;
    boolean wt;
    int V;
    List<List<Edge>> adj = new ArrayList<>();
    List<Edge> edges = new ArrayList<>();

    public Graph(int v, boolean d, boolean w) {
        V = v;
        dir = d;
        wt = w;
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        if (wt) {
            throw new IllegalArgumentException();
        }
        addEdgeInternal(u, v, 1);
    }

    public void addEdge(int u, int v, int w) {
        if (!wt) {
            throw new IllegalArgumentException();
        }
        addEdgeInternal(u, v, w);
    }

    private void addEdgeInternal(int u, int v, int w) {
        edges.add(new Edge(u, v, w));
        adj.get(u).add(new Edge(u, v, w));
        if (!dir) {
            adj.get(v).add(new Edge(v, u, w));
        }
    }

    public int getVertices() {
        return V;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public List<Edge> getNeighbors(int u) {
        return adj.get(u);
    }
}
