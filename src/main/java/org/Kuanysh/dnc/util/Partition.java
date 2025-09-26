package org.Kuanysh.dnc.util;

public class Partition {
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                Swap.swap(arr, i, j);
                i++;
            }
        }
        Swap.swap(arr, i, high);
        return i;
    }
}
