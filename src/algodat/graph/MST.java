package algodat.graph;

import java.util.*;

public class MST {
    public static List<Edge> kruskal(Graph g) {
        List<Edge> s = new ArrayList<>(g.getEdges());
        Collections.sort(s);
        int n = g.getVertices();
        int[] p = new int[n];
        int[] r = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = i;
        }
        List<Edge> m = new ArrayList<>();
        for (Edge e : s) {
            int a = f(p, e.src);
            int b = f(p, e.dest);
            if (a != b) {
                if (r[a] < r[b]) {
                    p[a] = b;
                } else if (r[a] > r[b]) {
                    p[b] = a;
                } else {
                    p[b] = a;
                    r[a]++;
                }
                m.add(e);
            }
        }
        return m;
    }

    static int f(int[] p, int x) {
        if (p[x] != x) {
            p[x] = f(p, p[x]);
        }
        return p[x];
    }

    public static List<Edge> prim(Graph g) {
        int n = g.getVertices();
        List<Edge> m = new ArrayList<>();
        if (n == 0) {
            return m;
        }
        boolean[] in = new boolean[n];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        for (int start = 0; start < n; start++) {
            if (in[start]) {
                continue;
            }
            in[start] = true;
            pq.addAll(g.getNeighbors(start));
            while (!pq.isEmpty()) {
                Edge e = pq.poll();
                if (in[e.dest]) {
                    continue;
                }
                in[e.dest] = true;
                m.add(e);
                for (Edge x : g.getNeighbors(e.dest)) {
                    if (!in[x.dest]) {
                        pq.add(x);
                    }
                }
            }
        }
        return m;
    }

    public static int totalWeight(List<Edge> e) {
        int s = 0;
        for (Edge x : e) {
            s += x.weight;
        }
        return s;
    }

    public static void printMST(List<Edge> e) {
        for (Edge x : e) {
            System.out.println("  " + x.src + "-" + x.dest + " (" + x.weight + ")");
        }
        System.out.println("  Total: " + totalWeight(e));
    }
}
