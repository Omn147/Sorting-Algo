package benchmark;

import algorithms.InsertionSort;
import algorithms.MergeSort;
import java.util.Arrays;

public class BenchmarkRunner {

    public static void runBenchmarks() {
        // Safe sizes for recursive array creation without stack overflow
        int[] sizes = {100, 500, 1000, 2000, 4000};
        int trials = 5;

        System.out.println("=== Empirical Timing Benchmarks (units: milliseconds) ===");
        System.out.println("Algorithm,Input_Pattern,Input_Size_N,Trial_1_ms,Trial_2_ms,Trial_3_ms,Trial_4_ms,Trial_5_ms,Mean_ms");

        for (int n : sizes) {
            int[] sortedInput = InputGenerator.createSortedArray(n);
            int[] mixedInput = InputGenerator.createMixedArray(n);
            int[] reverseInput = InputGenerator.createReverseArray(n);

            benchmarkBoth("Best (Sorted)", n, sortedInput, trials);
            benchmarkBoth("Average (Mixed)", n, mixedInput, trials);
            benchmarkBoth("Worst (Reverse)", n, reverseInput, trials);
        }
    }

    private static void benchmarkBoth(String patternName, int n, int[] baseArray, int trials) {
        measureSingleAlgorithm("Insertion Sort", patternName, n, baseArray, trials);
        measureSingleAlgorithm("Merge Sort", patternName, n, baseArray, trials);
    }

    private static void measureSingleAlgorithm(String algoName, String patternName, int n, int[] baseArray, int trials) {
        double[] trialTimesMs = new double[trials];
        double totalMs = 0.0;

        for (int t = 0; t < trials; t++) {
            // Array copy is outside the timed block so setup cost is excluded
            int[] copy = Arrays.copyOf(baseArray, baseArray.length);

            long startTime = System.nanoTime();
            if ("Insertion Sort".equals(algoName)) {
                InsertionSort.sort(copy);
            } else {
                MergeSort.sort(copy);
            }
            long endTime = System.nanoTime();

            double elapsedMs = (endTime - startTime) / 1_000_000.0;
            trialTimesMs[t] = elapsedMs;
            totalMs += elapsedMs;
        }

        double meanMs = totalMs / trials;
        System.out.printf("%s,%s,%d,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f%n",
                algoName, patternName, n,
                trialTimesMs[0], trialTimesMs[1], trialTimesMs[2], trialTimesMs[3], trialTimesMs[4],
                meanMs);
    }
}