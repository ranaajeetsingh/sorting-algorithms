package com.algorithms.sorting;

public class BubbleSort {
    private int[] A = null;

    public BubbleSort(int[] A){
        this.A = A;
    }

    public void sort(){
        for( int pass = 1 ; pass < A.length ; pass++){
            boolean swapped = false;
            for( int i = 0 ; i < A.length - pass ; i++){
                if(A[i] > A[i+1]){
                    swap(i,i+1);
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
            System.out.println("Pass: " + pass);
        }
    }

    private void swap(int idx1, int idx2){
        int temp = A[idx1];
        A[idx1] = A[idx2];
        A[idx2] = temp;
    }
}
