package org.Kuanysh.dnc.select;

import java.util.Arrays;

public class DeterministicSelectTest {

    public static int select(int[] arr, int k) {
        return selectHelper(arr, 0, arr.length - 1, k - 1);
    }

    private static int selectHelper(int[] arr, int left, int right, int k) {
        if (left == right) {
            return arr[left];
        }

        int pivot = getPivot(arr, left, right);
        int pivotIndex = partition(arr, left, right, pivot);

        if (k == pivotIndex) {
            return arr[k];
        } else if (k < pivotIndex) {
            return selectHelper(arr, left, pivotIndex - 1, k);
        } else {
            return selectHelper(arr, pivotIndex + 1, right, k);
        }
    }

    private static int getPivot(int[] arr, int left, int right) {
        if (right - left < 5) {
            Arrays.sort(arr, left, right + 1);
            return arr[left + (right - left) / 2];
        }

        int subRight = left;
        for (int i = left; i <= right; i += 5) {
            int subEnd = Math.min(i + 4, right);
            Arrays.sort(arr, i, subEnd + 1);
            int median = arr[i + (subEnd - i) / 2];
            arr[subRight++] = median;
        }

        return getPivot(arr, left, subRight - 1);
    }

    private static int partition(int[] arr, int left, int right, int pivotValue) {
        int i = left;
        int j = right;

        while (i <= j) {
            while (arr[i] < pivotValue) {
                i++;
            }
            while (arr[j] > pivotValue) {
                j--;
            }
            if (i <= j) {
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
                i++;
                j--;
            }
        }
        return i - 1;
    }
}
