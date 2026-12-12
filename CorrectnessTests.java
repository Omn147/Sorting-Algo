package tests;

import algorithms.InsertionSort;
import algorithms.MergeSort;
import java.util.Arrays;

public class CorrectnessTests {

    public static void runAllTests() {
        System.out.println("=== Running Correctness Tests ===");

        verifyCase("Empty Array", new int[]{}, new int[]{});
        verifyCase("Single Element", new int[]{42}, new int[]{42});
        verifyCase("Two Elements (Unsorted)", new int[]{9, 3}, new int[]{3, 9});
        verifyCase("Already Sorted", new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 3, 4, 5});
        verifyCase("Reverse Sorted", new int[]{5, 4, 3, 2, 1}, new int[]{1, 2, 3, 4, 5});
        verifyCase("Duplicate Values", new int[]{4, 2, 4, 1, 2}, new int[]{1, 2, 2, 4, 4});
        verifyCase("Negative Numbers", new int[]{-3, 10, -7, 0, 2}, new int[]{-7, -3, 0, 2, 10});

        System.out.println("All correctness tests completed.\n");
    }

    private static void verifyCase(String testName, int[] input, int[] expected) {
        int[] insertionCopy = Arrays.copyOf(input, input.length);
        int[] mergeCopy = Arrays.copyOf(input, input.length);

        InsertionSort.sort(insertionCopy);
        MergeSort.sort(mergeCopy);

        boolean insertionPassed = Arrays.equals(insertionCopy, expected);
        boolean mergePassed = Arrays.equals(mergeCopy, expected);

        System.out.printf("%-25s | Expected: %-18s | Insertion: %-6s | Merge: %-6s%n",
                testName,
                Arrays.toString(expected),
                insertionPassed ? "PASS" : "FAIL",
                mergePassed ? "PASS" : "FAIL");
    }
}