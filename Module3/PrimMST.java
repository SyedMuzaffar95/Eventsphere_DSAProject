package EventSphere.Module3;

import java.util.*;

/**
 * Prim's Algorithm for Minimum Spanning Tree
 * Optimizes event logistics network connections
 */
public class PrimMST {
    private int vertices;
    private int[][] graph;
    private static final int INFINITY = Integer.MAX_VALUE;

    public PrimMST(int vertices) {
        this.vertices = vertices;
        this.graph = new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                graph[i][j] = INFINITY;
            }
        }
    }

    public void addEdge(int u, int v, int weight) {
        graph[u][v] = weight;
        graph[v][u] = weight;
    }

    public void primMST() {
        System.out.println("\n=== Prim's Minimum Spanning Tree ===");
        boolean[] inMST = new boolean[vertices];
        int[] key = new int[vertices];
        int[] parent = new int[vertices];

        Arrays.fill(key, INFINITY);
        key[0] = 0;
        parent[0] = -1;

        int totalCost = 0;
        System.out.println("\nMST Edges:");

        for (int count = 0; count < vertices; count++) {
            int u = minKey(key, inMST);
            inMST[u] = true;

            if (parent[u] != -1) {
                System.out.println("Edge: " + parent[u] + " - " + u + ", Weight: " + key[u]);
                totalCost += key[u];
            }

            for (int v = 0; v < vertices; v++) {
                if (graph[u][v] != INFINITY && !inMST[v] && graph[u][v] < key[v]) {
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }

        System.out.println("\nTotal MST Cost: " + totalCost);
    }

    private int minKey(int[] key, boolean[] inMST) {
        int min = INFINITY;
        int minIndex = -1;

        for (int v = 0; v < vertices; v++) {
            if (!inMST[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    public void displayGraph() {
        System.out.println("\n=== Adjacency Matrix ===");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (graph[i][j] == INFINITY) {
                    System.out.print("∞ ");
                } else {
                    System.out.print(graph[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
