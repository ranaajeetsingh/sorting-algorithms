package com.algorithms.sorting;

public class InsertionSort {
    private int[] A = null;

    public InsertionSort(int[] A){
        this.A = A;
    }

    public void sort(){
        for( int pass = 1 ; pass < A.length ; pass++){
            int key = A[pass];
            int i = pass - 1;
            while( i >= 0 && A[i] > key){
                swap(i,i+1);
                i--;
            }
            A[i+1] = key;
        }
    }

    private void swap(int idx1, int idx2){
        int temp = A[idx1];
        A[idx1] = A[idx2];
        A[idx2] = temp;
    }
}
