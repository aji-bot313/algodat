package algodat.graph;

public class Edge implements Comparable<Edge> {
    public int src;
    public int dest;
    public int weight;

    public Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }

    @Override
    public int compareTo(Edge o) {
        return Integer.compare(weight, o.weight);
    }
}
