package EventSphere.Module1;

import EventSphere.Manager.Event;
import java.util.ArrayList;
import java.util.List;

/**
 * AVL Tree implementation for maintaining balanced event database
 * Uses EventID as the key for efficient event indexing
 */
public class AVLTree {

    class Node {
        Event event;
        Node left, right;
        int height;

        Node(Event event) {
            this.event = event;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    private int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    // Right Rotation (LL Case)
    private Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left Rotation (RR Case)
    private Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Insert Event
    public void insert(Event event) {
        root = insert(root, event);
        System.out.println("✓ Event inserted into AVL Tree: " + event.getEventName());
    }

    private Node insert(Node node, Event event) {
        if (node == null)
            return new Node(event);

        if (event.getEventId() < node.event.getEventId())
            node.left = insert(node.left, event);
        else if (event.getEventId() > node.event.getEventId())
            node.right = insert(node.right, event);
        else
            return node; // Duplicate

        node.height = 1 + max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && event.getEventId() < node.left.event.getEventId())
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && event.getEventId() > node.right.event.getEventId())
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && event.getEventId() > node.left.event.getEventId()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1 && event.getEventId() < node.right.event.getEventId()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Search Event by ID
    public Event search(int eventId) {
        Node temp = root;
        while (temp != null) {
            if (eventId == temp.event.getEventId())
                return temp.event;
            if (eventId < temp.event.getEventId())
                temp = temp.left;
            else
                temp = temp.right;
        }
        return null;
    }

    // Delete Event
    public void delete(int eventId) {
        root = delete(root, eventId);
        System.out.println("✓ Event deleted from AVL Tree");
    }

    private Node delete(Node node, int eventId) {
        if (node == null)
            return null;

        if (eventId < node.event.getEventId())
            node.left = delete(node.left, eventId);
        else if (eventId > node.event.getEventId())
            node.right = delete(node.right, eventId);
        else {
            if (node.left == null)
                return node.right;
            else if (node.right == null)
                return node.left;

            Node minNode = findMin(node.right);
            node.event = minNode.event;
            node.right = delete(node.right, minNode.event.getEventId());
        }

        if (node == null)
            return null;

        node.height = 1 + max(height(node.left), height(node.right));
        int balance = getBalance(node);

        if (balance > 1 && getBalance(node.left) >= 0)
            return rightRotate(node);
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && getBalance(node.right) <= 0)
            return leftRotate(node);
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    // Inorder Traversal
    public void inorder() {
        System.out.println("\n--- Inorder Traversal (AVL Tree) ---");
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node.event.getEventId() + ": " + node.event.getEventName());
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

    // Display tree statistics
    public void displayTreeInfo() {
        System.out.println("\n=== AVL Tree Statistics ===");
        System.out.println("Tree Height: " + height(root));
        System.out.println("Root Balance Factor: " + getBalance(root));
    }

    public void displayHeight() {
        System.out.println("AVL Tree Height : " + height(root));
    }
}