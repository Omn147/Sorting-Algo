package algorithms;

import java.util.Arrays;

public class MergeSort {

    private static int comparisons;
    private static int writes;

    // Pure sorting method used for accurate timing benchmarks
    public static void sort(int[] arr) {
        if (arr.length < 2) {
            return;
        }
        int[] temp = new int[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        System.arraycopy(arr, left, temp, left, right - left + 1);

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) {
                arr[k++] = temp[i++];
            } else {
                arr[k++] = temp[j++];
            }
        }

        while (i <= mid) {
            arr[k++] = temp[i++];
        }

        while (j <= right) {
            arr[k++] = temp[j++];
        }
    }

    // Step-by-step trace method for visualizing how Merge Sort divides and merges
    public static void sortWithTrace(int[] arr) {
        comparisons = 0;
        writes = 0;
        System.out.println("Initial array: " + Arrays.toString(arr));
        if (arr.length >= 2) {
            int[] temp = new int[arr.length];
            mergeSortTrace(arr, temp, 0, arr.length - 1);
        }
        System.out.println("Sorted array:  " + Arrays.toString(arr));
        System.out.println("Total comparisons: " + comparisons + ", Total writes: " + writes);
    }

    private static void mergeSortTrace(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortTrace(arr, temp, left, mid);
        mergeSortTrace(arr, temp, mid + 1, right);

        System.arraycopy(arr, left, temp, left, right - left + 1);
        System.out.println("Merge [" + left + ".." + right + "]: left "
                + Arrays.toString(Arrays.copyOfRange(temp, left, mid + 1))
                + ", right "
                + Arrays.toString(Arrays.copyOfRange(temp, mid + 1, right + 1)));

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            comparisons++;
            int v;
            if (temp[i] <= temp[j]) {
                v = temp[i++];
            } else {
                v = temp[j++];
            }
            arr[k++] = v;
            writes++;
            System.out.println("   take " + v + ": " + Arrays.toString(arr));
        }

        while (i <= mid) {
            int v = temp[i++];
            arr[k++] = v;
            writes++;
            System.out.println("   take " + v + ": " + Arrays.toString(arr));
        }

        while (j <= right) {
            int v = temp[j++];
            arr[k++] = v;
            writes++;
            System.out.println("   take " + v + ": " + Arrays.toString(arr));
        }

        System.out.println("Merged [" + left + ".." + right + "]:  " + Arrays.toString(arr));
    }
}