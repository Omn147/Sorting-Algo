package algorithms;

import java.util.Arrays;

public class InsertionSort {

    // Pure sorting method used for accurate timing benchmarks
    public static void sort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Step-by-step trace method for visualizing how Insertion Sort works
    public static void sortWithTrace(int[] arr) {
        int comparisons = 0;
        int shifts = 0;

        System.out.println("Initial array: " + Arrays.toString(arr));
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            boolean moved = false;

            System.out.println("Step " + i + " (inserted " + key + "): " + Arrays.toString(arr));

            while (j >= 0) {
                comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    shifts++;
                    j--;
                    moved = true;

                    // show the key at its current position while it moves left
                    int[] view = Arrays.copyOf(arr, arr.length);
                    view[j + 1] = key;
                    System.out.println("   move " + key + " left:      " + Arrays.toString(view));
                } else {
                    break;
                }
            }
            arr[j + 1] = key;

            if (!moved) {
                System.out.println("   no move:          " + Arrays.toString(arr));
            }
        }
        System.out.println("Sorted array:  " + Arrays.toString(arr));
        System.out.println("Total comparisons: " + comparisons + ", Total shifts: " + shifts);
    }
}