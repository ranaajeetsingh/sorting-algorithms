package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuickSortTest {

    @Test
    void sort() {
        int[] A = {10,80,30,90,40,50,70};

        QuickSort qs = new QuickSort(A);

        qs.sort();

        assertEquals(10,A[0]);
        assertEquals(90,A[A.length-1]);
    }
}
