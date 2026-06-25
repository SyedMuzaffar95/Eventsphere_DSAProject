package EventSphere.Module2;

import EventSphere.Manager.Event;
import java.util.ArrayList;
import java.util.List;

/**
 * B-Tree for indexing event booking database
 * Supports range queries on event dates and prices
 */
public class BTree {
    private static final int MIN_DEGREE = 3;

    class Node {
        List<Event> events;
        List<Node> children;
        boolean isLeaf;

        Node(boolean isLeaf) {
            this.isLeaf = isLeaf;
            this.events = new ArrayList<>();
            this.children = new ArrayList<>();
        }
    }

    private Node root;

    public BTree() {
        root = new Node(true);
    }

    // Insert Event
    public void insert(Event event) {
        Node root = this.root;

        if (root.events.size() == 2 * MIN_DEGREE - 1) {
            Node newRoot = new Node(false);
            newRoot.children.add(this.root);
            splitChild(newRoot, 0);
            this.root = newRoot;
        }

        insertNonFull(this.root, event);
        System.out.println("✓ Event inserted into B-Tree: " + event.getEventName());
    }

    private void insertNonFull(Node node, Event event) {
        int i = node.events.size() - 1;

        if (node.isLeaf) {
            node.events.add(null);
            while (i >= 0 && event.getEventId() < node.events.get(i).getEventId()) {
                node.events.set(i + 1, node.events.get(i));
                i--;
            }
            node.events.set(i + 1, event);
        } else {
            while (i >= 0 && event.getEventId() < node.events.get(i).getEventId()) {
                i--;
            }
            i++;

            if (node.children.get(i).events.size() == 2 * MIN_DEGREE - 1) {
                splitChild(node, i);
                if (event.getEventId() > node.events.get(i).getEventId()) {
                    i++;
                }
            }
            insertNonFull(node.children.get(i), event);
        }
    }

    private void splitChild(Node parent, int index) {
        Node fullChild = parent.children.get(index);
        Node newChild = new Node(fullChild.isLeaf);

        int midIndex = MIN_DEGREE - 1;
        Event midEvent = fullChild.events.get(midIndex);

        for (int i = midIndex + 1; i < fullChild.events.size(); i++) {
            newChild.events.add(fullChild.events.get(i));
        }

        if (!fullChild.isLeaf) {
            for (int i = midIndex + 1; i < fullChild.children.size(); i++) {
                newChild.children.add(fullChild.children.get(i));
            }
            fullChild.children.subList(midIndex + 1, fullChild.children.size()).clear();
        }

        fullChild.events.subList(midIndex, fullChild.events.size()).clear();

        parent.children.add(index + 1, newChild);
        parent.events.add(index, midEvent);
    }

    // Search Event by ID
    public Event search(int eventId) {
        return search(root, eventId);
    }

    private Event search(Node node, int eventId) {
        int i = 0;
        while (i < node.events.size() && eventId > node.events.get(i).getEventId()) {
            i++;
        }

        if (i < node.events.size() && eventId == node.events.get(i).getEventId()) {
            return node.events.get(i);
        }

        if (node.isLeaf) {
            return null;
        }

        return search(node.children.get(i), eventId);
    }

    // Range query - find all events with price in range
    public List<Event> rangeQuery(int minPrice, int maxPrice) {
        List<Event> result = new ArrayList<>();
        rangeQuery(root, minPrice, maxPrice, result);
        return result;
    }

    private void rangeQuery(Node node, int minPrice, int maxPrice, List<Event> result) {
        int i = 0;

        while (i < node.events.size()) {
            if (node.events.get(i).getTicketPrice() >= minPrice && 
                node.events.get(i).getTicketPrice() <= maxPrice) {
                result.add(node.events.get(i));
            }
            i++;
        }

        if (!node.isLeaf) {
            for (Node child : node.children) {
                rangeQuery(child, minPrice, maxPrice, result);
            }
        }
    }

    // Display all events in B-Tree
    public void displayAll() {
        System.out.println("\n=== B-Tree Events (Sorted) ===");
        displayAll(root);
        System.out.println();
    }

    private void displayAll(Node node) {
        int i = 0;
        for (i = 0; i < node.events.size(); i++) {
            if (!node.isLeaf) {
                displayAll(node.children.get(i));
            }
            System.out.println(node.events.get(i).getEventId() + ": " + 
                             node.events.get(i).getEventName() + " | Price: " + 
                             node.events.get(i).getTicketPrice());
        }

        if (!node.isLeaf) {
            displayAll(node.children.get(i));
        }
    }
}
