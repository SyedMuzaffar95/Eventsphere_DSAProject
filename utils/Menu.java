package EventSphere.utils;

import java.util.*;

/**
 * Menu utility for EventSphere application
 * Handles user interface and navigation
 */
public class Menu {
    private static Scanner scanner = new Scanner(System.in);

    public static void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     EventSphere - Smart Event Planning & Management         ║");
        System.out.println("║              System Menu                                    ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }

    public static void displayEventMenu() {
        System.out.println("\n=== EVENT MANAGEMENT ===");
        System.out.println("1. Add Event");
        System.out.println("2. Search Event");
        System.out.println("3. Display Events");
        System.out.println("4. Back to Main Menu");
    }

    public static void displayParticipantMenu() {
        System.out.println("\n=== PARTICIPANT MANAGEMENT ===");
        System.out.println("1. Add Participant");
        System.out.println("2. Search Participant");
        System.out.println("3. Display Participants");
        System.out.println("4. Back to Main Menu");
    }

    public static void displayTreeMenu() {
        System.out.println("\n=== TREE STRUCTURES (Module 1) ===");
        System.out.println("1. AVL Tree");
        System.out.println("2. Binary Search Tree");
        System.out.println("3. Back to Main Menu");
    }

    public static void displayRangeQueryMenu() {
        System.out.println("\n=== RANGE QUERIES & MULTIWAY TREES (Module 2) ===");
        System.out.println("1. B-Tree");
        System.out.println("2. Fenwick Tree");
        System.out.println("3. Segment Tree");
        System.out.println("4. Back to Main Menu");
    }

    public static void displayGraphMenu() {
        System.out.println("\n=== GRAPH ALGORITHMS (Module 3) ===");
        System.out.println("1. Graph Operations");
        System.out.println("2. BFS Traversal");
        System.out.println("3. DFS Traversal");
        System.out.println("4. Minimum Spanning Tree (Prim's)");
        System.out.println("5. Back to Main Menu");
    }

    public static void displayShortestPathMenu() {
        System.out.println("\n=== SHORTEST PATH ALGORITHMS (Module 4) ===");
        System.out.println("1. Dijkstra's Algorithm");
        System.out.println("2. Bellman-Ford Algorithm");
        System.out.println("3. Floyd-Warshall Algorithm");
        System.out.println("4. Topological Sort");
        System.out.println("5. Back to Main Menu");
    }

    public static void displaySortingMenu() {
        System.out.println("\n=== SORTING ALGORITHMS (Module 5) ===");
        System.out.println("1. Merge Sort");
        System.out.println("2. Quick Sort");
        System.out.println("3. Heap Sort");
        System.out.println("4. Counting Sort");
        System.out.println("5. Radix Sort");
        System.out.println("6. Back to Main Menu");
    }

    public static void displayGreedyDPMenu() {
        System.out.println("\n=== GREEDY & DYNAMIC PROGRAMMING (Module 6) ===");
        System.out.println("1. Activity Selection (Greedy)");
        System.out.println("2. Fractional Knapsack (Greedy)");
        System.out.println("3. 0/1 Knapsack (DP)");
        System.out.println("4. Longest Increasing Subsequence (DP)");
        System.out.println("5. Back to Main Menu");
    }

    public static int getUserChoice() {
        System.out.print("\nEnter your choice: ");
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    public static String getUserString() {
        return scanner.nextLine();
    }

    public static void displaySuccess(String message) {
        System.out.println("✓ " + message);
    }

    public static void displayError(String message) {
        System.out.println("✗ " + message);
    }

    public static void displayInfo(String message) {
        System.out.println("ℹ " + message);
    }

    public static void displaySeparator() {
        System.out.println("\n════════════════════════════════════════════════════════════════");
    }
}
