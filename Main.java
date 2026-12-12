import algorithms.InsertionSort;
import algorithms.MergeSort;
import benchmark.BenchmarkRunner;
import benchmark.InputGenerator;
import tests.CorrectnessTests;

public class Main {
    public static void main(String[] args) {

        // 1. Verify algorithm correctness
        CorrectnessTests.runAllTests();

        // 2. Step-by-step trace demonstration on a small sample array
        System.out.println("=== Step-by-Step Trace: Insertion Sort (Mixed Sample) ===");
        InsertionSort.sortWithTrace(InputGenerator.manualMixedSample());
        System.out.println();

        System.out.println("=== Step-by-Step Trace: Merge Sort (Mixed Sample) ===");
        MergeSort.sortWithTrace(InputGenerator.manualMixedSample());
        System.out.println();

        // 3. Run 5-trial timing benchmarks for Table 2 and graphs
        BenchmarkRunner.runBenchmarks();
    }
}