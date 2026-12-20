package examples.graph;

import Graph.Graph;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 2);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "E", 3);
        graph.addEdge("D", "E", 1);

        System.out.println("Adjacency List:");
        graph.printGraph();

        System.out.print("BFS dari A: ");
        graph.bfs("A");

        System.out.print("DFS dari A: ");
        graph.dfs("A");

        System.out.println("\nMST Prim dari A:");
        graph.prim("A");

        System.out.println("\nMST Kruskal:");
        graph.kruskal();

        graph.removeEdge("A", "C");
        System.out.println("\nSetelah removeEdge(A, C):");
        graph.printGraph();

        graph.removeVertex("D");
        System.out.println("\nSetelah removeVertex(D):");
        graph.printGraph();
    }
}
