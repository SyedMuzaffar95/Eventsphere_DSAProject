package EventSphere.Module1;

import EventSphere.Manager.Event;
import java.util.ArrayList;
import java.util.List;

/**
 * Binary Search Tree for maintaining event database
 * Used for efficient event lookups and sorted event retrieval
 */
public class BST {

    class Node {
        Event event;
        Node left, right;

        Node(Event event) {
            this.event = event;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    // Insert Event
    public void insert(Event event) {
        root = insert(root, event);
        System.out.println("✓ Event inserted into BST: " + event.getEventName());
    }

    private Node insert(Node node, Event event) {
        if (node == null) {
            return new Node(event);
        }

        if (event.getEventId() < node.event.getEventId()) {
            node.left = insert(node.left, event);
        } else if (event.getEventId() > node.event.getEventId()) {
            node.right = insert(node.right, event);
        }

        return node;
    }

    // Search Event by ID
    public Event search(int eventId) {
        return search(root, eventId);
    }

    private Event search(Node node, int eventId) {
        if (node == null) {
            return null;
        }

        if (eventId == node.event.getEventId()) {
            return node.event;
        } else if (eventId < node.event.getEventId()) {
            return search(node.left, eventId);
        } else {
            return search(node.right, eventId);
        }
    }

    // Delete Event
    public void delete(int eventId) {
        root = delete(root, eventId);
        System.out.println("✓ Event deleted from BST");
    }

    private Node delete(Node node, int eventId) {
        if (node == null) {
            return null;
        }

        if (eventId < node.event.getEventId()) {
            node.left = delete(node.left, eventId);
        } else if (eventId > node.event.getEventId()) {
            node.right = delete(node.right, eventId);
        } else {
            // Node to be deleted found
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }

            // Node with two children
            Node minNode = findMin(node.right);
            node.event = minNode.event;
            node.right = delete(node.right, minNode.event.getEventId());
        }

        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private Node findMax(Node node) {
        while (node.right != null) {
            node = node.right;
        }
        return node;
    }

    // Inorder Traversal (Sorted)
    public void inorder() {
        System.out.println("\n--- Inorder Traversal (BST) ---");
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node.event.getEventId() + ": " + node.event.getEventName() + 
                             " | Price: " + node.event.getTicketPrice());
            inorder(node.right);
        }
    }

    // Get all events in sorted order
    public List<Event> getAllEventsSorted() {
        List<Event> result = new ArrayList<>();
        inorderCollection(root, result);
        return result;
    }

    private void inorderCollection(Node node, List<Event> result) {
        if (node != null) {
            inorderCollection(node.left, result);
            result.add(node.event);
            inorderCollection(node.right, result);
        }
    }

    // Preorder Traversal
    public void preorder() {
        System.out.println("\n--- Preorder Traversal (BST) ---");
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node) {
        if (node != null) {
            System.out.println(node.event.getEventId() + ": " + node.event.getEventName());
            preorder(node.left);
            preorder(node.right);
        }
    }

    // Postorder Traversal
    public void postorder() {
        System.out.println("\n--- Postorder Traversal (BST) ---");
        postorder(root);
        System.out.println();
    }

    private void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.println(node.event.getEventId() + ": " + node.event.getEventName());
        }
    }

    // Count total events
    public int countEvents() {
        return countEvents(root);
    }

    private int countEvents(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + countEvents(node.left) + countEvents(node.right);
    }

    // Get height of tree
    public int getHeight() {
        return getHeight(root);
    }

    private int getHeight(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    // Display tree statistics
    public void displayTreeInfo() {
        System.out.println("\n=== BST Statistics ===");
        System.out.println("Total Events: " + countEvents());
        System.out.println("Tree Height: " + getHeight());
    }

    // Find events in price range
    public List<Event> findEventsByPrice(int minPrice, int maxPrice) {
        List<Event> result = new ArrayList<>();
        findByPrice(root, minPrice, maxPrice, result);
        return result;
    }

    private void findByPrice(Node node, int minPrice, int maxPrice, List<Event> result) {
        if (node != null) {
            if (node.event.getTicketPrice() >= minPrice && node.event.getTicketPrice() <= maxPrice) {
                result.add(node.event);
            }
            findByPrice(node.left, minPrice, maxPrice, result);
            findByPrice(node.right, minPrice, maxPrice, result);
        }
    }
}
