package org.Kuanysh.dnc.sort;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

public class MergeSortTest {

    @Test
    void testSmallArray() {
        int[] arr = {5, 2, 9, 1, 5, 6};
        int[] expected = arr.clone();
        Arrays.sort(expected);

        MergeSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testRandomArray() {
        Random rand = new Random();
        int[] arr = rand.ints(100, 0, 1000).toArray();
        int[] expected = arr.clone();
        Arrays.sort(expected);

        MergeSort.sort(arr);
        assertArrayEquals(expected, arr);
    }
}

