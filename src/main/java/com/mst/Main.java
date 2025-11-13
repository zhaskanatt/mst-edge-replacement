package com.mst;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(6);

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(2, 4, 5);
        graph.addEdge(3, 4, 7);
        graph.addEdge(3, 5, 8);
        graph.addEdge(4, 5, 6);

        System.out.println("MST EDGE REPLACEMENT DEMO");

        MSTHandler handler = new MSTHandler(graph);

        handler.displayMST();

        handler.removeAndReplace(2);
    }
}
