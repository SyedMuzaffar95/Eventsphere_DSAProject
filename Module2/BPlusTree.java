package EventSphere.Module2;

import EventSphere.Manager.Event;
import java.util.ArrayList;
import java.util.List;

/**
 * B+ Tree for indexing event database by ticket price
 * Supports efficient range queries as leaf nodes are linked
 */
public class BPlusTree {
    private int m; // Max children per node
    private Node root;

    private abstract class Node {
        List<Integer> keys;
        Node() {
            keys = new ArrayList<>();
        }
    }

    private class InternalNode extends Node {
        List<Node> children;
        InternalNode() {
            super();
            children = new ArrayList<>();
        }
    }

    private class LeafNode extends Node {
        List<List<Event>> values;
        LeafNode next;

        LeafNode() {
            super();
            values = new ArrayList<>();
            next = null;
        }
    }

    public BPlusTree(int m) {
        this.m = m;
        this.root = new LeafNode();
    }

    public void insert(Event event) {
        int key = event.getTicketPrice();
        Node result = insertRecursive(root, key, event);
        if (result != null) {
            InternalNode newRoot = new InternalNode();
            newRoot.keys.add(((InternalNode)result).keys.get(0));
            newRoot.children.add(root);
            newRoot.children.add(((InternalNode)result).children.get(0));
            root = newRoot;
        }
        System.out.println("✓ Event inserted into B+ Tree (Key: Price = " + key + ")");
    }

    private Node insertRecursive(Node node, int key, Event event) {
        if (node instanceof LeafNode) {
            LeafNode leaf = (LeafNode) node;
            int i = 0;
            while (i < leaf.keys.size() && leaf.keys.get(i) < key) {
                i++;
            }
            
            if (i < leaf.keys.size() && leaf.keys.get(i) == key) {
                leaf.values.get(i).add(event);
            } else {
                leaf.keys.add(i, key);
                List<Event> eventList = new ArrayList<>();
                eventList.add(event);
                leaf.values.add(i, eventList);
            }

            if (leaf.keys.size() == m) {
                LeafNode newLeaf = new LeafNode();
                int mid = m / 2;
                
                for (int j = mid; j < m; j++) {
                    newLeaf.keys.add(leaf.keys.get(j));
                    newLeaf.values.add(leaf.values.get(j));
                }
                
                leaf.keys.subList(mid, m).clear();
                leaf.values.subList(mid, m).clear();
                
                newLeaf.next = leaf.next;
                leaf.next = newLeaf;
                
                InternalNode splitNode = new InternalNode();
                splitNode.keys.add(newLeaf.keys.get(0));
                splitNode.children.add(newLeaf);
                return splitNode;
            }
            return null;
        } else {
            InternalNode internal = (InternalNode) node;
            int i = 0;
            while (i < internal.keys.size() && key >= internal.keys.get(i)) {
                i++;
            }
            
            Node split = insertRecursive(internal.children.get(i), key, event);
            if (split != null) {
                InternalNode splitInternal = (InternalNode) split;
                int splitKey = splitInternal.keys.get(0);
                Node splitChild = splitInternal.children.get(0);
                
                int j = 0;
                while (j < internal.keys.size() && internal.keys.get(j) < splitKey) {
                    j++;
                }
                
                internal.keys.add(j, splitKey);
                internal.children.add(j + 1, splitChild);
                
                if (internal.keys.size() == m) {
                    InternalNode newInternal = new InternalNode();
                    int mid = m / 2;
                    int promoteKey = internal.keys.get(mid);
                    
                    for (int k = mid + 1; k < m; k++) {
                        newInternal.keys.add(internal.keys.get(k));
                    }
                    for (int k = mid + 1; k <= m; k++) {
                        newInternal.children.add(internal.children.get(k));
                    }
                    
                    internal.keys.subList(mid, m).clear();
                    internal.children.subList(mid + 1, m + 1).clear();
                    
                    InternalNode retSplit = new InternalNode();
                    retSplit.keys.add(promoteKey);
                    retSplit.children.add(newInternal);
                    return retSplit;
                }
            }
            return null;
        }
    }

    public List<Event> rangeQuery(int minPrice, int maxPrice) {
        List<Event> result = new ArrayList<>();
        Node curr = root;
        
        while (curr instanceof InternalNode) {
            InternalNode internal = (InternalNode) curr;
            int i = 0;
            while (i < internal.keys.size() && minPrice >= internal.keys.get(i)) {
                i++;
            }
            curr = internal.children.get(i);
        }
        
        LeafNode leaf = (LeafNode) curr;
        while (leaf != null) {
            for (int i = 0; i < leaf.keys.size(); i++) {
                int key = leaf.keys.get(i);
                if (key >= minPrice && key <= maxPrice) {
                    result.addAll(leaf.values.get(i));
                } else if (key > maxPrice) {
                    return result; // Stop early since leaves are sorted
                }
            }
            leaf = leaf.next;
        }
        return result;
    }

    public void displayAll() {
        System.out.println("\n=== B+ Tree Events (Sorted by Price) ===");
        Node curr = root;
        while (curr instanceof InternalNode) {
            curr = ((InternalNode) curr).children.get(0);
        }
        LeafNode leaf = (LeafNode) curr;
        while (leaf != null) {
            for (int i = 0; i < leaf.keys.size(); i++) {
                for (Event e : leaf.values.get(i)) {
                    System.out.println(e.getEventId() + ": " + e.getEventName() + " | Price: " + e.getTicketPrice());
                }
            }
            leaf = leaf.next;
        }
        System.out.println();
    }
}
