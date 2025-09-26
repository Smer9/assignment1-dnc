package org.Kuanysh.dnc.sort;

import org.Kuanysh.dnc.util.Partition;
import org.Kuanysh.dnc.util.Swap;

import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

    public static void sort(int[] arr) {
        sort(arr, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int low, int high) {
        while (low < high) {
            int pivotIndex = low + rand.nextInt(high - low + 1);
            Swap.swap(arr, pivotIndex, high);
            int p = Partition.partition(arr, low, high);
            if (p - low < high - p) {
                sort(arr, low, p - 1);
                low = p + 1;
            } else {
                sort(arr, p + 1, high);
                high = p - 1;
            }
        }
    }
}
