package EventSphere.Module4;

import java.util.*;

/**
 * Dijkstra's Algorithm for shortest route optimization
 * Finds shortest paths from a source to all other vertices
 */
public class Dijkstra {
    private int vertices;
    private List<List<Edge>> adjacencyList;
    private static final int INFINITY = Integer.MAX_VALUE;

    public static class Edge {
        int destination, weight;

        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    public Dijkstra(int vertices) {
        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v, int weight) {
        adjacencyList.get(u).add(new Edge(v, weight));
    }

    public void dijkstra(int source) {
        System.out.println("\n=== Dijkstra's Shortest Path from Venue " + source + " ===");
        
        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];
        Arrays.fill(distance, INFINITY);
        distance[source] = 0;

        for (int i = 0; i < vertices - 1; i++) {
            int u = minDistance(distance, visited);
            if (u == -1) break;
            visited[u] = true;

            for (Edge edge : adjacencyList.get(u)) {
                if (!visited[edge.destination] && distance[u] != INFINITY &&
                    distance[u] + edge.weight < distance[edge.destination]) {
                    distance[edge.destination] = distance[u] + edge.weight;
                }
            }
        }

        displayDistances(distance);
    }

    private int minDistance(int[] distance, boolean[] visited) {
        int min = INFINITY;
        int minIndex = -1;

        for (int v = 0; v < vertices; v++) {
            if (!visited[v] && distance[v] < min) {
                min = distance[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    private void displayDistances(int[] distance) {
        System.out.println("Shortest distances:");
        for (int i = 0; i < vertices; i++) {
            if (distance[i] == INFINITY) {
                System.out.println("To Venue " + i + ": INF");
            } else {
                System.out.println("To Venue " + i + ": " + distance[i]);
            }
        }
    }
}
