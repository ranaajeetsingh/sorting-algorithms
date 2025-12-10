package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CountingSortTest {

    @Test
    void sort(){
        int[] A = {4,2,2,6,3,3,1,6,5,2,3};

        CountingSort cs = new CountingSort(A);

        cs.sort();

        assertEquals(1,A[0]);
        assertEquals(6,A[A.length-1]);
    }
}
