package examples.graph;

import Graph.Graph;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");
        graph.addEdge("D", "E");

        System.out.println("Adjacency List:");
        graph.printGraph();

        System.out.print("BFS dari A: ");
        graph.bfs("A");

        System.out.print("DFS dari A: ");
        graph.dfs("A");

        graph.removeEdge("A", "C");
        System.out.println("\nSetelah removeEdge(A, C):");
        graph.printGraph();

        graph.removeVertex("D");
        System.out.println("\nSetelah removeVertex(D):");
        graph.printGraph();
    }
}
