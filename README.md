# Minimum Spanning Tree Edge Replacement Algorithm

## Abstract

This repository presents an implementation of a minimum spanning tree (MST) edge replacement algorithm utilizing Kruskal's algorithm with Union-Find data structure. The program demonstrates the computational process of maintaining MST properties following edge deletion through efficient replacement edge identification.

## Introduction

In graph theory, the minimum spanning tree problem represents a fundamental optimization challenge where the objective is to connect all vertices in a weighted undirected graph using the minimum total edge weight. This implementation addresses the dynamic MST maintenance problem, specifically examining the scenario where an edge removal necessitates tree reconstruction through optimal replacement edge selection.

## Methodology

### Algorithm Design

The implementation employs a multi-phase approach comprising:

1. **MST Construction Phase**: Utilizes Kruskal's algorithm with disjoint-set data structure (Union-Find) for initial MST generation with time complexity $$O(E \log E)$$, where $$E$$ represents the number of edges.

2. **Edge Removal Phase**: Executes targeted edge elimination from the constructed MST.

3. **Component Analysis Phase**: Applies breadth-first search (BFS) traversal to identify disconnected components resulting from edge removal.

4. **Replacement Edge Selection Phase**: Implements linear scan of original edge set to determine minimum-weight edge connecting disjoint components.

5. **MST Reconstruction Phase**: Integrates replacement edge to restore tree connectivity while maintaining minimum weight property.

### Computational Complexity

- MST Construction: $$O(E \log E)$$
- Component Detection: $$O(V + E)$$
- Replacement Edge Search: $$O(E)$$
- Overall Complexity: $$O(E \log E)$$


## Implementation Details

### Data Structures

- **Edge Class**: Encapsulates edge properties (source vertex, destination vertex, weight) implementing Comparable interface for sorting operations
- **Graph Class**: Maintains adjacency representation and implements Kruskal's algorithm with Union-Find optimization
- **MSTHandler Class**: Orchestrates MST operations including construction, edge removal, and replacement

### Algorithmic Operations

The Kruskal's algorithm implementation utilizes path compression and union by rank heuristics to achieve near-linear amortized time complexity for disjoint-set operations. The component detection employs breadth-first search to partition vertices into distinct connected components following edge removal.

## Experimental Configuration

The default configuration utilizes a test graph with 6 vertices and 9 edges. Researchers may modify graph parameters in Main.java:

```java
graph.addEdge(source, destination, weight);
```

Edge removal index can be adjusted:

```java
handler.removeAndReplace(edgeIndex);
```

## Output Format

The program generates structured output displaying:
1. Original MST edge set with aggregate weight
2. Removed edge specification
3. Resulting component partition
4. Identified replacement edge
5. Reconstructed MST configuration

## Conclusion

This implementation demonstrates the fundamental principle that following edge removal from an MST, the minimum-weight edge connecting the resulting components represents the optimal replacement, preserving the MST property. This approach guarantees correctness while maintaining computational efficiency.