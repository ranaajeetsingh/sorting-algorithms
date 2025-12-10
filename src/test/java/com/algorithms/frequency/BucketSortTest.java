package com.algorithms.frequency;


import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BucketSortTest {

    @Test
    void sort() {
        int[] A = {4, 2, 2, 6, 3, 3, 1, 6, 5, 2, 3};

        BucketSort bs = new BucketSort(A);

        List<Integer> result = bs.sort();

        assertEquals(List.of(1,4,5,6,2,3),result);
    }
}