package EventSphere.Module2;

import java.util.Arrays;

/**
 * Segment Tree for efficient range queries and updates
 * Used for analytics such as registrations across time intervals
 */
public class SegmentTree {
    private int[] tree;
    private int[] arr;
    private int size;

    public SegmentTree(int size) {
        this.size = size;
        this.arr = new int[size];
        this.tree = new int[4 * size];
    }

    // Build segment tree
    public void build(int[] array) {
        if (array.length > size) {
            System.out.println("✗ Array too large");
            return;
        }

        this.arr = array.clone();
        if (array.length > 0) {
            build(1, 0, array.length - 1);
        }
        System.out.println("✓ Segment Tree built successfully");
    }

    private void build(int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            build(2 * node, start, mid);
            build(2 * node + 1, mid + 1, end);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    // Update point value
    public void update(int index, int value) {
        if (index < 0 || index >= arr.length) {
            System.out.println("✗ Invalid index");
            return;
        }
        arr[index] = value;
        update(1, 0, arr.length - 1, index, value);
        System.out.println("✓ Updated index " + index + " to " + value);
    }

    private void update(int node, int start, int end, int index, int value) {
        if (start == end) {
            tree[node] = value;
        } else {
            int mid = (start + end) / 2;
            if (index <= mid) {
                update(2 * node, start, mid, index, value);
            } else {
                update(2 * node + 1, mid + 1, end, index, value);
            }
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    // Range sum query [l, r]
    public long rangeSum(int left, int right) {
        if (left < 0 || right >= arr.length || left > right) {
            return 0;
        }
        return rangeSum(1, 0, arr.length - 1, left, right);
    }

    private long rangeSum(int node, int start, int end, int left, int right) {
        if (right < start || end < left) {
            return 0;
        }

        if (left <= start && end <= right) {
            return tree[node];
        }

        int mid = (start + end) / 2;
        long p1 = rangeSum(2 * node, start, mid, left, right);
        long p2 = rangeSum(2 * node + 1, mid + 1, end, left, right);

        return p1 + p2;
    }

    // Range maximum query
    public int rangeMax(int left, int right) {
        if (left < 0 || right >= arr.length || left > right) {
            return Integer.MIN_VALUE;
        }
        return rangeMax(1, 0, arr.length - 1, left, right);
    }

    private int rangeMax(int node, int start, int end, int left, int right) {
        if (right < start || end < left) {
            return Integer.MIN_VALUE;
        }

        if (left <= start && end <= right) {
            return tree[node]; // Assuming tree stores max values when built for max
        }

        int mid = (start + end) / 2;
        int p1 = rangeMax(2 * node, start, mid, left, right);
        int p2 = rangeMax(2 * node + 1, mid + 1, end, left, right);

        return Math.max(p1, p2);
    }

    // Display tree statistics
    public void displayStatistics() {
        System.out.println("\n=== Segment Tree Statistics ===");
        System.out.print("Array: ");
        System.out.println(Arrays.toString(arr));

        if (arr.length > 0) {
            System.out.println("Total Sum: " + rangeSum(0, arr.length - 1));
            System.out.println("Array Length: " + arr.length);
        }
    }

    // Display range statistics
    public void displayRangeStats(int left, int right) {
        if (left >= 0 && right < arr.length && left <= right) {
            long sum = rangeSum(left, right);
            System.out.println("\n=== Range [" + left + ", " + right + "] ===");
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + String.format("%.2f", (double) sum / (right - left + 1)));
        }
    }
}
