package EventSphere.Module6;

import java.util.*;

/**
 * 0/1 Knapsack Problem - Dynamic Programming
 * Maximize value within weight constraint
 * Used for resource allocation and event scheduling
 */
public class Knapsack {

    public static class Item {
        String name;
        int weight;
        int value;

        public Item(String name, int weight, int value) {
            this.name = name;
            this.weight = weight;
            this.value = value;
        }

        @Override
        public String toString() {
            return name + " (W:" + weight + ", V:" + value + ")";
        }
    }

    public static int knapsack01(List<Item> items, int capacity) {
        System.out.println("\n=== 0/1 Knapsack Problem ===");
        System.out.println("Capacity: " + capacity);
        System.out.println("Items:");
        for (Item item : items) {
            System.out.println("  " + item);
        }

        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                if (item.weight <= w) {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        item.value + dp[i - 1][w - item.weight]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Trace back to find selected items
        List<Item> selected = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selected.add(items.get(i - 1));
                w -= items.get(i - 1).weight;
            }
        }

        System.out.println("\n✓ Selected Items:");
        int totalWeight = 0;
        for (Item item : selected) {
            System.out.println("  " + item);
            totalWeight += item.weight;
        }

        System.out.println("\nTotal Weight: " + totalWeight);
        System.out.println("Total Value: " + dp[n][capacity]);
        
        return dp[n][capacity];
    }
}
