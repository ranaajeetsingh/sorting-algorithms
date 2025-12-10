package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BubbleSortTest {

    @Test
    void sort() {
        int[] A = {2,3,5,4,6,8};

        BubbleSort bs = new BubbleSort(A);

        bs.sort();

        assertEquals(2,A[0]);
        assertEquals(8,A[A.length-1]);
    }
}
