package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InsertionSortTest {

    @Test
    void sort() {
        int[] A = {12,11,13,5,6};

        InsertionSort is = new InsertionSort(A);

        is.sort();

        assertEquals(5,A[0]);
        assertEquals(13,A[A.length-1]);
    }
}
