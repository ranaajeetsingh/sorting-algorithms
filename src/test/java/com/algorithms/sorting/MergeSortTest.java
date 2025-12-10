package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MergeSortTest {

    @Test
    void sort() {
        int[] A = {38,27,43,3,9,82,10};

        MergeSort ms = new MergeSort(A);

        int[] result = ms.sort();

        assertEquals(3,result[0]);
        assertEquals(82,result[result.length-1]);
    }
}
