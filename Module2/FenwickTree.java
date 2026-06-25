package EventSphere.Module2;

/**
 * Fenwick Tree (Binary Indexed Tree) for efficient cumulative statistics
 * Used for tracking cumulative participant registrations across time intervals
 */
public class FenwickTree {
    private int[] tree;
    private int[] arr;
    private int size;

    // Constructor
    public FenwickTree(int size) {
        this.size = size;
        tree = new int[size + 1];
        arr = new int[size];
    }

    // Update value at index by adding delta
    public void update(int index, int delta) {
        if (index < 0 || index >= size) {
            System.out.println("✗ Invalid index");
            return;
        }

        arr[index] += delta;
        index++; // Fenwick tree is 1-indexed

        while (index <= size) {
            tree[index] += delta;
            index += index & (-index);
        }
    }

    // Set value at index
    public void set(int index, int value) {
        if (index < 0 || index >= size) {
            System.out.println("✗ Invalid index");
            return;
        }
        int delta = value - arr[index];
        update(index, delta);
    }

    // Get prefix sum up to index (inclusive)
    public long getPrefixSum(int index) {
        if (index < 0 || index >= size) {
            return 0;
        }

        index++; // Fenwick tree is 1-indexed
        long sum = 0;

        while (index > 0) {
            sum += tree[index];
            index -= index & (-index);
        }

        return sum;
    }

    // Get range sum [left, right]
    public long getRangeSum(int left, int right) {
        if (left < 0 || right >= size || left > right) {
            return 0;
        }

        if (left == 0) {
            return getPrefixSum(right);
        }

        return getPrefixSum(right) - getPrefixSum(left - 1);
    }

    // Build tree from array
    public void buildTree(int[] arr) {
        if (arr.length > size) {
            System.out.println("✗ Array too large");
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            update(i, arr[i]);
        }
        System.out.println("✓ Fenwick Tree built from array");
    }

    // Display Fenwick Tree
    public void displayTree() {
        System.out.println("\n=== Fenwick Tree ===");
        System.out.print("Original Array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.print("Fenwick Tree:   ");
        for (int i = 1; i <= size; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();
    }

    // Display cumulative sums
    public void displayCumulativeSums() {
        System.out.println("\n=== Cumulative Statistics ===");
        for (int i = 0; i < size; i++) {
            System.out.println("Index " + i + ": Prefix Sum = " + getPrefixSum(i));
        }
    }
}