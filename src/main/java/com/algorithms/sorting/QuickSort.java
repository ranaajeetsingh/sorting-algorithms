package com.algorithms.sorting;

public class QuickSort {
    private int[] A = null;

    public QuickSort(int[] A){
        this.A = A;
    }

    public void sort(){
        quick(0,A.length-1);
    }

    private void quick(int low, int high){
        if( low < high){
            int index = partition(low,high);
            quick(low,index-1);
            quick(index+1,high);
        }
    }

    private int partition(int low, int high){
        int pivot = A[high];
        int i = low - 1;

        for( int j = low ; j < high ; j++){
            if(A[j] <= pivot){
                i++;
                int temp = A[j];
                A[j] = A[i];
                A[i] = temp;
            }
        }
        A[high] = A[i+1];
        A[i+1] = pivot;
        return i+1;
    }
}
