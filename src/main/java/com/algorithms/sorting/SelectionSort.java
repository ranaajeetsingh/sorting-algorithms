package com.algorithms.sorting;

public class SelectionSort {
    private int[] A = null;

    public SelectionSort(int[] A){
        this.A = A;
    }

    public void sort(){
        for( int pass = 0 ; pass <= A.length - 2 ; pass++){
            int minIndex = pass;
            for( int i = pass + 1 ; i < A.length ; i++){
                if(A[minIndex] > A[i]){
                    minIndex = i;
                }
            }
            if( A[minIndex] < A[pass]){
                swap(pass,minIndex);
            }
        }
    }

    private void swap(int idx1,int idx2){
        int temp = A[idx1];
        A[idx1] = A[idx2];
        A[idx2] = temp;
    }
}
