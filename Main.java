package EventSphere;

import EventSphere.Manager.Event;
import EventSphere.Manager.Participant;
import EventSphere.Model.*;
import EventSphere.Module1.*;
import EventSphere.Module2.*;
import EventSphere.Module3.*;
import EventSphere.Module4.*;
import EventSphere.Module5.*;
import EventSphere.Module6.*;
import EventSphere.utils.Menu;

import java.util.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
/**
 * EventSphere Main Application
 * Smart Event Planning & Management System
 * Demonstrates comprehensive DSA implementations
 */
public class Main {
    private static EventManager eventManager;
    private static ParticipantManager participantManager;
    private static AVLTree avlTree;
    private static EventSphere.Module1.BST bst;
    private static BTree bTree;
    private static BPlusTree bPlusTree;
    private static FenwickTree fenwickTree;
    private static SegmentTree segmentTree;
    private static Graph graph;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        initializeSystem();
        mainMenu();
    }

    private static void initializeSystem() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     EventSphere - Smart Event Planning & Management         ║");
        System.out.println("║           Initializing Advanced DSA System...               ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        eventManager = new EventManager();
        participantManager = new ParticipantManager();
        avlTree = new AVLTree();
        bst = new EventSphere.Module1.BST();
        bTree = new BTree();
        bPlusTree = new BPlusTree(3);
        fenwickTree = new FenwickTree(20);
        segmentTree = new SegmentTree(20);
        graph = new Graph(6);

        System.out.println("✓ System initialized successfully!\n");
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║                    MAIN MENU                               ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║ 1. Manage Events                                           ║");
            System.out.println("║ 2. Manage Participants                                     ║");
            System.out.println("║ 3. Tree Structures (Module 1)                              ║");
            System.out.println("║ 4. Range Queries & Multiway Trees (Module 2)               ║");
            System.out.println("║ 5. Graph Algorithms (Module 3)                             ║");
            System.out.println("║ 6. Shortest Path Algorithms (Module 4)                     ║");
            System.out.println("║ 7. Sorting Algorithms (Module 5)                           ║");
            System.out.println("║ 8. Greedy & Dynamic Programming (Module 6)                 ║");
            System.out.println("║ 9. System Status & Demo                                    ║");
            System.out.println("║ 0. Exit                                                    ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    eventManagementMenu();
                    break;
                case 2:
                    participantManagementMenu();
                    break;
                case 3:
                    treeStructuresMenu();
                    break;
                case 4:
                    rangeQueriesMenu();
                    break;
                case 5:
                    graphAlgorithmsMenu();
                    break;
                case 6:
                    shortestPathMenu();
                    break;
                case 7:
                    sortingAlgorithmsMenu();
                    break;
                case 8:
                    greedyDPMenu();
                    break;
                case 9:
                    systemStatusDemo();
                    break;
                case 0:
                    System.out.println("\n✓ Thank you for using EventSphere. Goodbye!");
                    return;
                default:
                    System.out.println("✗ Invalid choice. Please try again.");
            }
        }
    }

    private static void eventManagementMenu() {
        while (true) {
            System.out.println("\n=== Event Management ===");
            System.out.println("1. Add Event");
            System.out.println("2. Search Event");
            System.out.println("3. Display All Events");
            System.out.println("4. Display Events by Price Range");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    addEventMenu();
                    break;
                case 2:
                    searchEventMenu();
                    break;
                case 3:
                    eventManager.displayEvents();
                    break;
                case 4:
                    System.out.print("Enter min price: ");
                    int minPrice = getIntInput();
                    System.out.print("Enter max price: ");
                    int maxPrice = getIntInput();
                    eventManager.displayEventsByRange(minPrice, maxPrice);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void addEventMenu() {
        System.out.print("Enter Event ID: ");
        int eventId = getIntInput();
        scanner.nextLine();
        System.out.print("Enter Event Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Venue: ");
        String venue = scanner.nextLine();
        System.out.print("Enter Date: ");
        String date = scanner.nextLine();
        System.out.print("Enter Ticket Price: ");
        int price = getIntInput();

        Event event = new Event(eventId, name, venue, date, price);
        eventManager.addEvent(event);
        avlTree.insert(event);
        bst.insert(event);
        bTree.insert(event);
        bPlusTree.insert(event);
    }

    private static void searchEventMenu() {
        System.out.print("Enter Event ID: ");
        int eventId = getIntInput();

        Event event = avlTree.search(eventId);
        if (event != null) {
            System.out.println("\n✓ Event found:");
            System.out.println(event);
        } else {
            System.out.println("✗ Event not found");
        }
    }

    private static void participantManagementMenu() {
        while (true) {
            System.out.println("\n=== Participant Management ===");
            System.out.println("1. Add Participant");
            System.out.println("2. Display All Participants");
            System.out.println("3. Register for Event");
            System.out.println("4. Top Participants");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    System.out.print("Enter Participant ID: ");
                    int id = getIntInput();
                    scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    Participant p = new Participant(id, name, email);
                    participantManager.addParticipant(p);
                    break;
                case 2:
                    participantManager.displayParticipants();
                    break;
                case 3:
                    System.out.print("Enter Participant ID: ");
                    int pId = getIntInput();
                    participantManager.registerParticipant(pId);
                    break;
                case 4:
                    System.out.print("How many top participants? ");
                    int count = getIntInput();
                    participantManager.displayTopParticipants(count);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void treeStructuresMenu() {
        while (true) {
            System.out.println("\n=== Tree Structures (Module 1) ===");
            System.out.println("1. AVL Tree Operations");
            System.out.println("2. Binary Search Tree Operations");
            System.out.println("3. Compare Trees");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    avlTree.displayTreeInfo();
                    avlTree.inorder();
                    break;
                case 2:
                    bst.displayTreeInfo();
                    bst.inorder();
                    break;
                case 3:
                    System.out.println("\n=== AVL vs BST Comparison ===");
                    System.out.println("AVL Tree ensures balanced structure for O(log n) operations");
                    System.out.println("BST may become unbalanced, resulting in O(n) worst case");
                    break;
                case 4:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void rangeQueriesMenu() {
        while (true) {
            System.out.println("\n=== Range Queries & Multiway Trees (Module 2) ===");
            System.out.println("1. B-Tree Operations");
            System.out.println("2. Fenwick Tree (Binary Indexed Tree)");
            System.out.println("3. Segment Tree");
            System.out.println("4. B+ Tree Operations");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    bTree.displayAll();
                    System.out.print("\nEnter min price for range query: ");
                    int minP = getIntInput();
                    System.out.print("Enter max price: ");
                    int maxP = getIntInput();
                    List<Event> results = bTree.rangeQuery(minP, maxP);
                    System.out.println("Events in range [" + minP + ", " + maxP + "]: " + results.size());
                    break;
                case 2:
                    int[] testArr = {1, 2, 3, 4, 5};
                    fenwickTree.buildTree(testArr);
                    fenwickTree.displayTree();
                    fenwickTree.displayCumulativeSums();
                    break;
                case 3:
                    int[] testArr2 = {1, 3, 5, 7, 9, 11};
                    segmentTree.build(testArr2);
                    System.out.print("\\nEnter range start: ");
                    int start = getIntInput();
                    System.out.print("Enter range end: ");
                    int end = getIntInput();
                    segmentTree.displayRangeStats(start, end);
                    break;
                case 4:
                    bPlusTree.displayAll();
                    System.out.print("\nEnter min price for B+ Tree range query: ");
                    int minBPlus = getIntInput();
                    System.out.print("Enter max price: ");
                    int maxBPlus = getIntInput();
                    List<Event> resultsBPlus = bPlusTree.rangeQuery(minBPlus, maxBPlus);
                    System.out.println("Events in range [" + minBPlus + ", " + maxBPlus + "]: " + resultsBPlus.size());
                    break;
                case 5:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void graphAlgorithmsMenu() {
        while (true) {
            System.out.println("\n=== Graph Algorithms (Module 3) ===");
            System.out.println("1. Build Sample Graph");
            System.out.println("2. BFS Traversal");
            System.out.println("3. DFS Traversal");
            System.out.println("4. Minimum Spanning Tree (Prim's)");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    setupSampleGraph();
                    break;
                case 2:
                    BFS bfs = new BFS(6);
                    for (int i = 0; i < 6; i++) {
                        for (Graph.Edge edge : graph.getAdjacencyList(i)) {
                            bfs.addEdge(i, edge.destination);
                        }
                    }
                    bfs.traverse(0);
                    break;
                case 3:
                    DFS dfs = new DFS(6);
                    for (int i = 0; i < 6; i++) {
                        for (Graph.Edge edge : graph.getAdjacencyList(i)) {
                            dfs.addEdge(i, edge.destination);
                        }
                    }
                    dfs.traverse(0);
                    break;
                case 4:
                    PrimMST prim = new PrimMST(6);
                    for (int i = 0; i < 6; i++) {
                        for (Graph.Edge edge : graph.getAdjacencyList(i)) {
                            prim.addEdge(i, edge.destination, edge.weight);
                        }
                    }
                    prim.primMST();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void setupSampleGraph() {
        System.out.println("✓ Setting up sample venue network...");
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 8);
        graph.addEdge(3, 4, 2);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 3);
        graph.displayGraph();
    }

    private static void shortestPathMenu() {
        while (true) {
            System.out.println("\n=== Shortest Path Algorithms (Module 4) ===");
            System.out.println("1. Dijkstra's Algorithm");
            System.out.println("2. Bellman-Ford Algorithm");
            System.out.println("3. Floyd-Warshall Algorithm");
            System.out.println("4. Topological Sorting");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    Dijkstra dijkstra = new Dijkstra(6);
                    for (int i = 0; i < 6; i++) {
                        for (Graph.Edge edge : graph.getAdjacencyList(i)) {
                            dijkstra.addEdge(i, edge.destination, edge.weight);
                        }
                    }
                    dijkstra.dijkstra(0);
                    break;
                case 2:
                    BellmanFord bf = new BellmanFord(6);
                    for (int i = 0; i < 6; i++) {
                        for (Graph.Edge edge : graph.getAdjacencyList(i)) {
                            bf.addEdge(i, edge.destination, edge.weight);
                        }
                    }
                    bf.bellmanFord(0);
                    break;
                case 3:
                    FloydWarshall fw = new FloydWarshall(6);
                    for (int i = 0; i < 6; i++) {
                        for (Graph.Edge edge : graph.getAdjacencyList(i)) {
                            fw.addEdge(i, edge.destination, edge.weight);
                        }
                    }
                    fw.floydWarshall();
                    break;
                case 4:
                    TopologicalSort ts = new TopologicalSort(6);
                    ts.addEdge(5, 2);
                    ts.addEdge(5, 0);
                    ts.addEdge(4, 0);
                    ts.addEdge(4, 1);
                    ts.addEdge(2, 3);
                    ts.addEdge(3, 1);
                    ts.displayGraph();
                    ts.topologicalSort();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void sortingAlgorithmsMenu() {
        while (true) {
            System.out.println("\n=== Sorting Algorithms (Module 5) ===");
            System.out.println("1. Merge Sort");
            System.out.println("2. Quick Sort");
            System.out.println("3. Heap Sort");
            System.out.println("4. Counting Sort");
            System.out.println("5. Radix Sort");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            if (choice == 6) return;
            if (choice < 1 || choice > 6) {
                System.out.println("✗ Invalid choice");
                continue;
            }

            int[] arr = {64, 34, 25, 12, 22, 11, 90};
            System.out.println("\nOriginal Array: " + Arrays.toString(arr));

            switch (choice) {
                case 1:
                    MergeSort.mergeSort(arr);
                    MergeSort.displayArray(arr);
                    break;
                case 2:
                    QuickSort.quickSort(arr);
                    QuickSort.displayArray(arr);
                    break;
                case 3:
                    HeapSort.heapSort(arr);
                    HeapSort.displayArray(arr);
                    break;
                case 4:
                    CountingSort.countingSort(arr);
                    CountingSort.displayArray(arr);
                    break;
                case 5:
                    RadixSort.radixSort(arr);
                    RadixSort.displayArray(arr);
                    break;
            }
        }
    }

    private static void greedyDPMenu() {
        while (true) {
            System.out.println("\n=== Greedy & Dynamic Programming (Module 6) ===");
            System.out.println("1. Activity Selection");
            System.out.println("2. Fractional Knapsack");
            System.out.println("3. 0/1 Knapsack");
            System.out.println("4. Longest Increasing Subsequence");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    List<ActivitySelection.Activity> activities = new ArrayList<>();
                    activities.add(new ActivitySelection.Activity("Event A", 1, 4));
                    activities.add(new ActivitySelection.Activity("Event B", 3, 5));
                    activities.add(new ActivitySelection.Activity("Event C", 0, 6));
                    activities.add(new ActivitySelection.Activity("Event D", 5, 7));
                    activities.add(new ActivitySelection.Activity("Event E", 8, 9));
                    List<ActivitySelection.Activity> selected = ActivitySelection.selectActivities(activities);
                    ActivitySelection.displaySelected(selected);
                    break;
                case 2:
                    List<FractionalKnapsack.Item> fracItems = new ArrayList<>();
                    fracItems.add(new FractionalKnapsack.Item("Resource 1", 10, 60));
                    fracItems.add(new FractionalKnapsack.Item("Resource 2", 20, 100));
                    fracItems.add(new FractionalKnapsack.Item("Resource 3", 30, 120));
                    FractionalKnapsack.fractionalKnapsack(fracItems, 50);
                    break;
                case 3:
                    List<Knapsack.Item> items = new ArrayList<>();
                    items.add(new Knapsack.Item("Project A", 10, 60));
                    items.add(new Knapsack.Item("Project B", 20, 100));
                    items.add(new Knapsack.Item("Project C", 30, 120));
                    Knapsack.knapsack01(items, 50);
                    break;
                case 4:
                    int[] lisArr = {10, 22, 9, 33, 21, 50, 41, 60, 80};
                    LIS.findLIS(lisArr);
                    LIS.findLISSequence(lisArr);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("✗ Invalid choice");
            }
        }
    }

    private static void systemStatusDemo() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              SYSTEM STATUS & DEMONSTRATION                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.println("\n📊 Quick Data Add & Display Demo:\n");

        // Add sample events
        if (eventManager.getEvents().isEmpty()) {
            Event e1 = new Event(101, "Tech Conference 2024", "Convention Center", "2024-12-01", 5000);
            Event e2 = new Event(102, "Music Festival", "Central Park", "2024-12-15", 2000);
            Event e3 = new Event(103, "Startup Summit", "Business Hub", "2024-12-20", 3000);

            eventManager.addEvent(e1);
            eventManager.addEvent(e2);
            eventManager.addEvent(e3);

            avlTree.insert(e1);
            avlTree.insert(e2);
            avlTree.insert(e3);
            bPlusTree.insert(e1);
            bPlusTree.insert(e2);
            bPlusTree.insert(e3);
        }

        eventManager.displayEvents();

        // Add sample participants
        if (participantManager.getParticipants().isEmpty()) {
            Participant p1 = new Participant(1, "John Doe", "john@example.com");
            Participant p2 = new Participant(2, "Jane Smith", "jane@example.com");
            Participant p3 = new Participant(3, "Bob Johnson", "bob@example.com");

            participantManager.addParticipant(p1);
            participantManager.addParticipant(p2);
            participantManager.addParticipant(p3);
        }

        participantManager.displayParticipants();

        System.out.println("\n✓ System is fully operational with all DSA modules loaded!");
    }

    private static int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }
}

