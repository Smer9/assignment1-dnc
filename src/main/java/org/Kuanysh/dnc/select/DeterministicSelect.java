package org.Kuanysh.dnc.select;

import org.Kuanysh.dnc.util.Swap;

import java.util.Arrays;

public class DeterministicSelect {
    public static int select(int[] arr, int k) {
        return select(arr, 0, arr.length - 1, k);
    }

    private static int select(int[] arr, int low, int high, int k) {
        if (low == high) return arr[low];

        int pivot = medianOfMedians(arr, low, high);
        int pivotIndex = partition(arr, low, high, pivot);

        int length = pivotIndex - low + 1;
        if (k == length) return arr[pivotIndex];
        else if (k < length) return select(arr, low, pivotIndex - 1, k);
        else return select(arr, pivotIndex + 1, high, k - length);
    }

    private static int medianOfMedians(int[] arr, int low, int high) {
        int n = high - low + 1;
        if (n < 5) {
            Arrays.sort(arr, low, high + 1);
            return arr[low + n / 2];
        }
        int[] medians = new int[(n + 4) / 5];
        for (int i = 0; i < medians.length; i++) {
            int subLow = low + i * 5;
            int subHigh = Math.min(subLow + 4, high);
            Arrays.sort(arr, subLow, subHigh + 1);
            medians[i] = arr[subLow + (subHigh - subLow) / 2];
        }
        return medianOfMedians(medians, 0, medians.length - 1);
    }

    private static int partition(int[] arr, int low, int high, int pivot) {
        int i = low, j = high;
        while (i <= j) {
            while (arr[i] < pivot) i++;
            while (arr[j] > pivot) j--;
            if (i <= j) {
                Swap.swap(arr, i, j);
                i++;
                j--;
            }
        }
        return i - 1;
    }
}
