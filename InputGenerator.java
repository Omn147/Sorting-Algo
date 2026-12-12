package benchmark;

public class InputGenerator {

    // Small manual arrays for quick step-by-step trace visualization
    public static int[] manualSortedSample() {
        return new int[]{1, 2, 3, 4, 5, 6, 7, 8};
    }

    public static int[] manualMixedSample() {
        return new int[]{7, 2, 8, 1, 5, 3, 6, 4};
    }

    public static int[] manualReverseSample() {
        return new int[]{8, 7, 6, 5, 4, 3, 2, 1};
    }

    // Recursive array builders for benchmark sizes n (no loops or seeds)
    public static int[] createSortedArray(int n) {
        int[] arr = new int[n];
        fillSorted(arr, 0);
        return arr;
    }

    private static void fillSorted(int[] arr, int index) {
        if (index >= arr.length) {
            return;
        }
        arr[index] = index + 1;
        fillSorted(arr, index + 1);
    }

    public static int[] createMixedArray(int n) {
        int[] arr = new int[n];
        fillMixed(arr, 0);
        return arr;
    }

    private static void fillMixed(int[] arr, int index) {
        if (index >= arr.length) {
            return;
        }
        arr[index] = ((index * 37) + 13) % (arr.length * 3 + 7);
        fillMixed(arr, index + 1);
    }

    public static int[] createReverseArray(int n) {
        int[] arr = new int[n];
        fillReverse(arr, 0, arr.length);
        return arr;
    }

    private static void fillReverse(int[] arr, int index, int value) {
        if (index >= arr.length) {
            return;
        }
        arr[index] = value;
        fillReverse(arr, index + 1, value - 1);
    }
}