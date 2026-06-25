package EventSphere.Module4;

import java.util.*;

/**
 * Floyd-Warshall Algorithm for all-pairs shortest paths
 * Analyzes connectivity between all venues in event network
 */
public class FloydWarshall {
    private int vertices;
    private int[][] distance;
    private static final int INFINITY = Integer.MAX_VALUE / 2;

    public FloydWarshall(int vertices) {
        this.vertices = vertices;
        this.distance = new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (i == j) {
                    distance[i][j] = 0;
                } else {
                    distance[i][j] = INFINITY;
                }
            }
        }
    }

    public void addEdge(int u, int v, int weight) {
        distance[u][v] = weight;
    }

    public void floydWarshall() {
        System.out.println("\n=== Floyd-Warshall All-Pairs Shortest Path ===");

        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    if (distance[i][k] != INFINITY && distance[k][j] != INFINITY) {
                        distance[i][j] = Math.min(distance[i][j],
                                distance[i][k] + distance[k][j]);
                    }
                }
            }
        }

        displayMatrix();
    }

    private void displayMatrix() {
        System.out.println("\nAll-Pairs Shortest Distance Matrix:");
        System.out.print("    ");
        for (int i = 0; i < vertices; i++) {
            System.out.print("V" + i + "  ");
        }
        System.out.println();

        for (int i = 0; i < vertices; i++) {
            System.out.print("V" + i + ": ");
            for (int j = 0; j < vertices; j++) {
                if (distance[i][j] == INFINITY) {
                    System.out.print("∞  ");
                } else {
                    System.out.print(String.format("%2d ", distance[i][j]));
                }
            }
            System.out.println();
        }
    }

    public int getDistance(int i, int j) {
        return distance[i][j];
    }
}
