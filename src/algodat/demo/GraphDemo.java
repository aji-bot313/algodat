package algodat.demo;

import algodat.graph.*;

public class GraphDemo {
    public static void main(String[] a) {
        run();
    }

    public static void run() {
        System.out.println("\n===== GRAPH DEMO (by Aijiazi) =====");
        Graph g = new Graph(5, false, true);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(0, 3, 6);
        System.out.println("Kruskal:");
        MST.printMST(MST.kruskal(g));
        System.out.println("Dijkstra from 0:");
        Dijkstra.printShortestPaths(g, 0);
    }
}
