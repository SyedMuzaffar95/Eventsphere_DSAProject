package EventSphere.Module4;

import java.util.*;

/**
 * Topological Sorting for scheduling event activities in dependency order
 * Useful for scheduling tasks that have dependencies
 */
public class TopologicalSort {
    private int vertices;
    private List<List<Integer>> adjacencyList;

    public TopologicalSort(int vertices) {
        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        adjacencyList.get(u).add(v);
    }

    public void topologicalSort() {
        System.out.println("\n=== Topological Sorting (Activity Scheduling) ===");

        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, visited, stack);
            }
        }

        System.out.println("Event Activity Execution Order:");
        while (!stack.isEmpty()) {
            System.out.print("Activity " + stack.pop() + " ");
        }
        System.out.println();
    }

    private void dfs(int vertex, boolean[] visited, Stack<Integer> stack) {
        visited[vertex] = true;

        for (int neighbor : adjacencyList.get(vertex)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, stack);
            }
        }

        stack.push(vertex);
    }

    // Detect cycle using Kahn's algorithm
    public boolean hasCycle() {
        int[] inDegree = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            for (int neighbor : adjacencyList.get(i)) {
                inDegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < vertices; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            count++;

            for (int neighbor : adjacencyList.get(vertex)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return count != vertices;
    }

    public void displayGraph() {
        System.out.println("\n=== Dependency Graph ===");
        for (int i = 0; i < vertices; i++) {
            System.out.print("Activity " + i + " -> ");
            for (int neighbor : adjacencyList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }
}
