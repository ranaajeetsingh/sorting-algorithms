package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HeapSortTest {

    @Test
    void sort() {
        int[] A = {10,20,15,30,40};

        HeapSort hs = new HeapSort(A);

        hs.sort();

        assertEquals(10,A[0]);
        assertEquals(40,A[A.length-1]);
    }
}
