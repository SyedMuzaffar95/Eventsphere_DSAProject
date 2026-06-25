package EventSphere.Module3;

import java.util.*;

/**
 * DFS (Depth-First Search) for detecting scheduling conflicts and network analysis
 */
public class DFS {
    private int vertices;
    private List<List<Integer>> adjacencyList;

    public DFS(int vertices) {
        this.vertices = vertices;
        adjacencyList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        adjacencyList.get(u).add(v);
        adjacencyList.get(v).add(u);
    }

    // Standard DFS
    public void traverse(int start) {
        System.out.println("\n=== DFS Traversal from Vertex " + start + " ===");
        boolean[] visited = new boolean[vertices];
        traverseHelper(start, visited);
        System.out.println();
    }

    private void traverseHelper(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");

        for (int neighbor : adjacencyList.get(vertex)) {
            if (!visited[neighbor]) {
                traverseHelper(neighbor, visited);
            }
        }
    }

    // Detect cycle
    public boolean hasCycle() {
        boolean[] visited = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (hasCycleDFS(i, -1, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasCycleDFS(int vertex, int parent, boolean[] visited) {
        visited[vertex] = true;

        for (int neighbor : adjacencyList.get(vertex)) {
            if (!visited[neighbor]) {
                if (hasCycleDFS(neighbor, vertex, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    // Find all connected components
    public int countConnectedComponents() {
        boolean[] visited = new boolean[vertices];
        int components = 0;

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                traverseHelper(i, visited);
                components++;
            }
        }
        return components;
    }

    // Check if graph is connected
    public boolean isConnected() {
        return countConnectedComponents() == 1;
    }

    public void displayGraph() {
        System.out.println("\n=== Graph Adjacency List ===");
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + ": ");
            for (int neighbor : adjacencyList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }
}
