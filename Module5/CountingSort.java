package EventSphere.Module5;

/**
 * Counting Sort Algorithm - O(n + k)
 * Linear time sorting for event registrations
 * Efficient for sorting small range of integers
 */
public class CountingSort {

    public static void countingSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        int max = getMax(arr);
        int min = getMin(arr);
        int range = max - min + 1;

        int[] count = new int[range];
        int[] output = new int[arr.length];

        // Store count of occurrences
        for (int num : arr) {
            count[num - min]++;
        }

        // Update count array with cumulative counts
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        // Build output array
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }

        // Copy output to original array
        System.arraycopy(output, 0, arr, 0, arr.length);
        System.out.println("✓ Counting Sort completed");
    }

    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        return max;
    }

    private static int getMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) min = num;
        }
        return min;
    }

    public static void displayArray(int[] arr) {
        System.out.print("Sorted Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
