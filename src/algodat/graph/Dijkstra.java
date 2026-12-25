package algodat.graph;

import java.util.*;

public class Dijkstra {
    static class N implements Comparable<N> {
        int v;
        int d;

        N(int v, int d) {
            this.v = v;
            this.d = d;
        }

        @Override
        public int compareTo(N o) {
            return Integer.compare(d, o.d);
        }
    }

    public static int[] shortestPaths(Graph g, int s, int[] p) {
        int n = g.getVertices();
        for (Edge e : g.getEdges()) {
            if (e.weight < 0) {
                throw new IllegalArgumentException();
            }
        }
        int[] d = new int[n];
        Arrays.fill(d, Integer.MAX_VALUE);
        Arrays.fill(p, -1);
        d[s] = 0;
        PriorityQueue<N> pq = new PriorityQueue<>();
        pq.add(new N(s, 0));
        while (!pq.isEmpty()) {
            N c = pq.poll();
            if (c.d > d[c.v]) {
                continue;
            }
            for (Edge e : g.getNeighbors(c.v)) {
                if (d[c.v] == Integer.MAX_VALUE || e.weight > Integer.MAX_VALUE - d[c.v]) {
                    continue;
                }
                int nd = d[c.v] + e.weight;
                if (nd < d[e.dest]) {
                    d[e.dest] = nd;
                    p[e.dest] = c.v;
                    pq.add(new N(e.dest, nd));
                }
            }
        }
        return d;
    }

    public static List<Integer> getPath(int[] p, int t) {
        List<Integer> path = new ArrayList<>();
        for (int c = t; c != -1; c = p[c]) {
            path.add(c);
        }
        Collections.reverse(path);
        return path;
    }

    public static void printShortestPaths(Graph g, int s) {
        int[] p = new int[g.getVertices()];
        int[] d = shortestPaths(g, s, p);
        for (int i = 0; i < g.getVertices(); i++) {
            System.out.println("  V" + i + ": " + (d[i] == Integer.MAX_VALUE ? "unreachable" : d[i] + " path=" + getPath(p, i)));
        }
    }
}
