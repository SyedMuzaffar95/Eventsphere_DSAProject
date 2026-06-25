package EventSphere.Module3;

import EventSphere.Model.Venue;
import java.util.*;

/**
 * Graph representation for venue connections and event logistics networks
 */
public class Graph {
    private int vertices;
    private List<List<Edge>> adjacencyList;
    private Map<Integer, Venue> venueMap;

    public static class Edge {
        public int destination;
        public int weight;

        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    public Graph(int vertices) {
        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>();
        this.venueMap = new HashMap<>();

        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add venue
    public void addVenue(int id, Venue venue) {
        venueMap.put(id, venue);
        System.out.println("✓ Venue added: " + venue.getVenueName());
    }

    // Get venue
    public Venue getVenue(int id) {
        return venueMap.get(id);
    }

    // Add edge (bidirectional for venue network)
    public void addEdge(int u, int v, int weight) {
        if (u >= 0 && u < vertices && v >= 0 && v < vertices) {
            adjacencyList.get(u).add(new Edge(v, weight));
            adjacencyList.get(v).add(new Edge(u, weight));
            System.out.println("✓ Edge added: Venue " + u + " <-> Venue " + v + " (Distance: " + weight + ")");
        }
    }

    // Add directed edge
    public void addDirectedEdge(int u, int v, int weight) {
        if (u >= 0 && u < vertices && v >= 0 && v < vertices) {
            adjacencyList.get(u).add(new Edge(v, weight));
            System.out.println("✓ Directed edge added: " + u + " -> " + v);
        }
    }

    // BFS traversal
    public void bfs(int start) {
        System.out.println("\n=== BFS Traversal from Venue " + start + " ===");
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            for (Edge edge : adjacencyList.get(vertex)) {
                if (!visited[edge.destination]) {
                    visited[edge.destination] = true;
                    queue.add(edge.destination);
                }
            }
        }
        System.out.println();
    }

    // DFS traversal
    public void dfs(int start) {
        System.out.println("\n=== DFS Traversal from Venue " + start + " ===");
        boolean[] visited = new boolean[vertices];
        dfsHelper(start, visited);
        System.out.println();
    }

    private void dfsHelper(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");

        for (Edge edge : adjacencyList.get(vertex)) {
            if (!visited[edge.destination]) {
                dfsHelper(edge.destination, visited);
            }
        }
    }

    // Detect cycle using DFS
    public boolean hasCycle() {
        boolean[] visited = new boolean[vertices];
        boolean[] recStack = new boolean[vertices];

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (hasCycleDFS(i, visited, recStack)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasCycleDFS(int vertex, boolean[] visited, boolean[] recStack) {
        visited[vertex] = true;
        recStack[vertex] = true;

        for (Edge edge : adjacencyList.get(vertex)) {
            if (!visited[edge.destination]) {
                if (hasCycleDFS(edge.destination, visited, recStack)) {
                    return true;
                }
            } else if (recStack[edge.destination]) {
                return true;
            }
        }

        recStack[vertex] = false;
        return false;
    }

    // Check connectivity
    public boolean isConnected() {
        boolean[] visited = new boolean[vertices];
        dfsHelperVisit(0, visited);

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                return false;
            }
        }
        return true;
    }

    private void dfsHelperVisit(int vertex, boolean[] visited) {
        visited[vertex] = true;
        for (Edge edge : adjacencyList.get(vertex)) {
            if (!visited[edge.destination]) {
                dfsHelperVisit(edge.destination, visited);
            }
        }
    }

    // Display adjacency list
    public void displayGraph() {
        System.out.println("\n=== Graph Adjacency List ===");
        for (int i = 0; i < vertices; i++) {
            System.out.print("Venue " + i + ": ");
            for (Edge edge : adjacencyList.get(i)) {
                System.out.print(edge.destination + "(w:" + edge.weight + ") ");
            }
            System.out.println();
        }
    }

    public int getVertexCount() {
        return vertices;
    }

    public List<Edge> getAdjacencyList(int vertex) {
        if (vertex >= 0 && vertex < vertices) {
            return adjacencyList.get(vertex);
        }
        return new ArrayList<>();
    }
}
