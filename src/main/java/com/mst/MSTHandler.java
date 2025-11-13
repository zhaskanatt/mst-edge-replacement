package com.mst;

import java.util.*;

public class MSTHandler {
    private Graph graph;
    private List<Edge> mst;

    public MSTHandler(Graph graph) {
        this.graph = graph;
        this.mst = graph.kruskalMST();
    }

    public void displayMST() {
        System.out.println("\nOriginal MST");
        int totalWeight = 0;
        for (Edge edge : mst) {
            System.out.println(edge);
            totalWeight += edge.weight;
        }
        System.out.println("Total MST weight: " + totalWeight);
    }

    public void removeAndReplace(int edgeIndex) {
        if (edgeIndex < 0 || edgeIndex >= mst.size()) {
            System.out.println("Invalid edge index!");
            return;
        }

        Edge removedEdge = mst.get(edgeIndex);
        System.out.println("\nRemoving Edge");
        System.out.println("Removed: " + removedEdge);

        List<Edge> newMST = new ArrayList<>(mst);
        newMST.remove(edgeIndex);

        Set<Integer> component1 = graph.findComponent(newMST, removedEdge.src);
        Set<Integer> component2 = new HashSet<>();
        for (int i = 0; i < graph.getVertices(); i++) {
            if (!component1.contains(i)) {
                component2.add(i);
            }
        }

        System.out.println("\nComponents After Removal");
        System.out.println("Component 1: " + component1);
        System.out.println("Component 2: " + component2);

        Edge replacement = findReplacementEdge(component1, component2);

        if (replacement != null) {
            newMST.add(replacement);
            System.out.println("\nReplacement Edge Found");
            System.out.println("Added: " + replacement);

            System.out.println("\nNew MST");
            int totalWeight = 0;
            for (Edge edge : newMST) {
                System.out.println(edge);
                totalWeight += edge.weight;
            }
            System.out.println("Total MST weight: " + totalWeight);
        } else {
            System.out.println("\nNo replacement edge found - graph is disconnected!");
        }
    }

    private Edge findReplacementEdge(Set<Integer> component1, Set<Integer> component2) {
        Edge bestEdge = null;
        int minWeight = Integer.MAX_VALUE;

        for (Edge edge : graph.getEdges()) {
            boolean connects = (component1.contains(edge.src) && component2.contains(edge.dest)) ||
                    (component2.contains(edge.src) && component1.contains(edge.dest));

            if (connects && edge.weight < minWeight) {
                minWeight = edge.weight;
                bestEdge = edge;
            }
        }

        return bestEdge;
    }
}
