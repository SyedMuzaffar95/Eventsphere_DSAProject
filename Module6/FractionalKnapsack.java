package EventSphere.Module6;

import java.util.*;

/**
 * Fractional Knapsack Problem - Greedy Algorithm
 * Maximize value with items that can be divided
 * Used for allocating venue capacity efficiently
 */
public class FractionalKnapsack {

    public static class Item {
        String name;
        int weight;
        int value;
        double ratio;

        public Item(String name, int weight, int value) {
            this.name = name;
            this.weight = weight;
            this.value = value;
            this.ratio = (double) value / weight;
        }

        @Override
        public String toString() {
            return name + " (W:" + weight + ", V:" + value + ", Ratio:" + 
                   String.format("%.2f", ratio) + ")";
        }
    }

    public static double fractionalKnapsack(List<Item> items, int capacity) {
        System.out.println("\n=== Fractional Knapsack Problem ===");
        System.out.println("Capacity: " + capacity);

        // Sort by value-to-weight ratio
        items.sort((a, b) -> Double.compare(b.ratio, a.ratio));

        System.out.println("\nItems sorted by value/weight ratio:");
        for (Item item : items) {
            System.out.println(item);
        }

        double totalValue = 0.0;
        int remainingCapacity = capacity;

        System.out.println("\n✓ Knapsack Packing:");
        for (Item item : items) {
            if (remainingCapacity >= item.weight) {
                System.out.println("Take full " + item.name + " (" + item.weight + " units)");
                totalValue += item.value;
                remainingCapacity -= item.weight;
            } else if (remainingCapacity > 0) {
                double fraction = (double) remainingCapacity / item.weight;
                System.out.println("Take " + String.format("%.2f", fraction * 100) + "% of " + 
                                 item.name + " (" + remainingCapacity + " units)");
                totalValue += fraction * item.value;
                remainingCapacity = 0;
            }

            if (remainingCapacity == 0) break;
        }

        System.out.println("\nMaximum Value: " + String.format("%.2f", totalValue));
        return totalValue;
    }
}
