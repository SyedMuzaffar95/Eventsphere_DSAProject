package EventSphere.Module4;

import java.util.*;

/**
 * Bellman-Ford Algorithm for shortest path with negative weights
 * Detects negative cycles in weighted event networks
 */
public class BellmanFord {
    private int vertices;
    private List<Edge> edges;
    private static final int INFINITY = Integer.MAX_VALUE / 2;

    public static class Edge {
        int source, destination, weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    public BellmanFord(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
    }

    public void addEdge(int source, int destination, int weight) {
        edges.add(new Edge(source, destination, weight));
    }

    public void bellmanFord(int source) {
        System.out.println("\n=== Bellman-Ford Shortest Path from Venue " + source + " ===");

        int[] distance = new int[vertices];
        Arrays.fill(distance, INFINITY);
        distance[source] = 0;

        // Relax all edges vertices-1 times
        for (int i = 0; i < vertices - 1; i++) {
            for (Edge edge : edges) {
                if (distance[edge.source] != INFINITY &&
                    distance[edge.source] + edge.weight < distance[edge.destination]) {
                    distance[edge.destination] = distance[edge.source] + edge.weight;
                }
            }
        }

        // Check for negative cycles
        boolean hasNegativeCycle = false;
        for (Edge edge : edges) {
            if (distance[edge.source] != INFINITY &&
                distance[edge.source] + edge.weight < distance[edge.destination]) {
                hasNegativeCycle = true;
                break;
            }
        }

        if (hasNegativeCycle) {
            System.out.println("✗ Graph contains negative cycle!");
        } else {
            displayDistances(distance);
        }
    }

    private void displayDistances(int[] distance) {
        System.out.println("Shortest distances (handles negative weights):");
        for (int i = 0; i < vertices; i++) {
            if (distance[i] == INFINITY) {
                System.out.println("To Venue " + i + ": INF");
            } else {
                System.out.println("To Venue " + i + ": " + distance[i]);
            }
        }
    }
}
