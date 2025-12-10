package com.algorithms.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RadixSortTest {

    @Test
    void sort() {
        int[] A = {104,112,141,211,211,254,370,423,526,537};

        RadixSort rs = new RadixSort(A);

        rs.sort();

        assertEquals(104,A[0]);
        assertEquals(537,A[A.length-1]);
    }
}
