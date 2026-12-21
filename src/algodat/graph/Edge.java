package algodat.graph;
public class Edge implements Comparable<Edge> { public int src,dest,weight; public Edge(int s,int d,int w){src=s;dest=d;weight=w;} public int compareTo(Edge o){return Integer.compare(weight,o.weight);} }

