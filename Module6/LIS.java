package EventSphere.Module6;

import java.util.*;

/**
 * Longest Increasing Subsequence - Dynamic Programming
 * Used for analyzing event attendance trends
 */
public class LIS {

    public static int findLIS(int[] arr) {
        System.out.println("\n=== Longest Increasing Subsequence ===");

        if (arr == null || arr.length == 0) {
            return 0;
        }

        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        int maxLength = 0;
        for (int len : dp) {
            maxLength = Math.max(maxLength, len);
        }

        System.out.println("Input Array:");
        printArray(arr);
        System.out.println("\n✓ Longest Increasing Subsequence Length: " + maxLength);
        
        return maxLength;
    }

    public static List<Integer> findLISSequence(int[] arr) {
        System.out.println("\n=== Longest Increasing Subsequence (Sequence) ===");
        
        if (arr == null || arr.length == 0) {
            return new ArrayList<>();
        }

        int n = arr.length;
        int[] dp = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
        }

        // Find index with maximum LIS length
        int maxIndex = 0;
        for (int i = 1; i < n; i++) {
            if (dp[i] > dp[maxIndex]) {
                maxIndex = i;
            }
        }

        // Reconstruct LIS
        List<Integer> lis = new ArrayList<>();
        int idx = maxIndex;
        while (idx != -1) {
            lis.add(0, arr[idx]);
            idx = parent[idx];
        }

        System.out.println("\n✓ LIS Sequence: " + lis);
        System.out.println("Length: " + lis.size());
        
        return lis;
    }

    private static void printArray(int[] arr) {
        System.out.print("[ ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.print("]\n");
    }
}
