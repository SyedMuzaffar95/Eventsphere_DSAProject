package EventSphere.Module3;

import EventSphere.Manager.Event;

public class BST {

    class Node {
        Event event;
        Node left, right;

        Node(Event event) {
            this.event = event;
            left = right = null;
        }
    }

    private Node root;

    // Insert Event
    public void insert(Event event) {
        root = insertRec(root, event);
    }

    private Node insertRec(Node root, Event event) {

        if (root == null)
            return new Node(event);

        if (event.getEventId() < root.event.getEventId())
            root.left = insertRec(root.left, event);

        else if (event.getEventId() > root.event.getEventId())
            root.right = insertRec(root.right, event);

        return root;
    }

    // Search Event
    public Event search(int eventId) {
        Node node = searchRec(root, eventId);

        if (node != null)
            return node.event;

        return null;
    }

    private Node searchRec(Node root, int eventId) {

        if (root == null || root.event.getEventId() == eventId)
            return root;

        if (eventId < root.event.getEventId())
            return searchRec(root.left, eventId);

        return searchRec(root.right, eventId);
    }

    // Delete Event
    public void delete(int eventId) {
        root = deleteRec(root, eventId);
    }

    private Node deleteRec(Node root, int eventId) {

        if (root == null)
            return null;

        if (eventId < root.event.getEventId()) {

            root.left = deleteRec(root.left, eventId);

        } else if (eventId > root.event.getEventId()) {

            root.right = deleteRec(root.right, eventId);

        } else {

            if (root.left == null)
                return root.right;

            if (root.right == null)
                return root.left;

            Node min = minValue(root.right);

            root.event = min.event;

            root.right = deleteRec(root.right, min.event.getEventId());
        }

        return root;
    }

    private Node minValue(Node node) {

        while (node.left != null)
            node = node.left;

        return node;
    }

    // Inorder Traversal
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node root) {

        if (root != null) {

            inorderRec(root.left);

            System.out.println(root.event);

            inorderRec(root.right);

        }

    }

    // Preorder Traversal
    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node root) {

        if (root != null) {

            System.out.println(root.event);

            preorderRec(root.left);

            preorderRec(root.right);

        }

    }

    // Postorder Traversal
    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node root) {

        if (root != null) {

            postorderRec(root.left);

            postorderRec(root.right);

            System.out.println(root.event);

        }

    }

    // Display all traversals
    public void displayTraversals() {

        System.out.println("\nInorder Traversal");
        inorder();

        System.out.println("\nPreorder Traversal");
        preorder();

        System.out.println("\nPostorder Traversal");
        postorder();
    }
}