package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectionSortTest {

    @Test
    void sort() {
        int[] A = {29,10,14,37,13};

        SelectionSort ss = new SelectionSort(A);

        ss.sort();

        assertEquals(10,A[0]);
        assertEquals(37,A[A.length-1]);
    }
}
