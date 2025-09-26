package org.Kuanysh.dnc;

import org.Kuanysh.dnc.sort.MergeSort;
import org.Kuanysh.dnc.sort.QuickSort;
import org.Kuanysh.dnc.select.DeterministicSelect;

public class App {
    public static void main(String[] args) {
        System.out.println("Assignment 1: Divide and Conquer Algorithms");

        int[] arr = {5, 2, 9, 1, 5, 6};

        // MergeSort
        MergeSort.sort(arr);
        System.out.println("Sorted (MergeSort): ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        // QuickSort
        int[] arr2 = {3, 7, 8, 5, 2, 1, 9};
        QuickSort.sort(arr2);
        System.out.println("Sorted (QuickSort): ");
        for (int x : arr2) System.out.print(x + " ");
        System.out.println();

        // Select (k-th smallest)
        int k = 3;
        int kth = DeterministicSelect.select(arr2, k);
        System.out.println(k + "-th smallest element: " + kth);
    }
}
