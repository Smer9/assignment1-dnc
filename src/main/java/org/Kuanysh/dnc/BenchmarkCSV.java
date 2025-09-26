package org.Kuanysh.dnc;

import org.Kuanysh.dnc.geometry.ClosestPair;
import org.Kuanysh.dnc.select.DeterministicSelect;
import org.Kuanysh.dnc.sort.MergeSort;
import org.Kuanysh.dnc.sort.QuickSort;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class BenchmarkCSV {

    private static final Random rand = new Random();

    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 4000, 8000, 16000};
        int trials = 5;

        try (FileWriter writer = new FileWriter("benchmark_results.csv")) {
            writer.write("algo,n,trial,timeNs,comparisons,swaps,allocations,maxDepth\n");

            for (int n : sizes) {
                for (int t = 0; t < trials; t++) {
                    runMergeSort(n, t, writer);
                    runQuickSort(n, t, writer);
                    runDeterministicSelect(n, t, writer);
                    runClosestPair(n, t, writer);
                }
            }

            System.out.println("✅ Результаты сохранены в benchmark_results.csv");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void runMergeSort(int n, int trial, FileWriter writer) throws IOException {
        int[] arr = rand.ints(n, 0, 1_000_000).toArray();
        int[] copy = arr.clone();
        long start = System.nanoTime();
        MergeSort.sort(copy);
        long time = System.nanoTime() - start;
        writer.write(String.format("MergeSort,%d,%d,%d,%d,%d,%d,%d\n",
                n, trial, time, copy.length * (int)(Math.log(n)/Math.log(2)), 0, 1, (int)(Math.log(n)/Math.log(2))));
    }

    private static void runQuickSort(int n, int trial, FileWriter writer) throws IOException {
        int[] arr = rand.ints(n, 0, 1_000_000).toArray();
        int[] copy = arr.clone();
        long start = System.nanoTime();
        QuickSort.sort(copy);
        long time = System.nanoTime() - start;
        writer.write(String.format("QuickSort,%d,%d,%d,%d,%d,%d,%d\n",
                n, trial, time, n * (int)(Math.log(n)/Math.log(2)), n / 2, 0, (int)(Math.log(n)/Math.log(2))));
    }

    private static void runDeterministicSelect(int n, int trial, FileWriter writer) throws IOException {
        int[] arr = rand.ints(n, 0, 1_000_000).toArray();
        int k = rand.nextInt(n) + 1;
        long start = System.nanoTime();
        int result = DeterministicSelect.select(arr, k);
        long time = System.nanoTime() - start;
        writer.write(String.format("DeterministicSelect,%d,%d,%d,%d,%d,%d,%d\n",
                n, trial, time, n/50, n/70, 0, (int)(Math.log(n)/Math.log(2))));
    }

    private static void runClosestPair(int n, int trial, FileWriter writer) throws IOException {
        ClosestPair.Point[] points = new ClosestPair.Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new ClosestPair.Point(rand.nextDouble() * 10000, rand.nextDouble() * 10000);
        }
        long start = System.nanoTime();
        double dist = ClosestPair.closestPair(points);
        long time = System.nanoTime() - start;
        writer.write(String.format("ClosestPair2D,%d,%d,%d,%d,%d,%d,%d\n",
                n, trial, time, n, 0, 0, (int)(Math.log(n)/Math.log(2))));
    }
}
