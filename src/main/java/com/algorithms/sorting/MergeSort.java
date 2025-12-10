package com.algorithms.sorting;

public class MergeSort {
    private int[] A = null;

    public MergeSort(int[] A){
        this.A = A;
    }

    public int[] sort(){
        return divide(0,A.length-1);
    }

    private int[] divide(int low, int high){
        if( low == high){
            return new int[]{A[low]};
        }
        int mid = low + (high-low)/2;
        int[] left = divide(low,mid);
        int[] right = divide(mid+1,high);
        return merge(left,right);
    }

    private int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length+right.length];
        int i = 0, j = 0, k = 0;
        while( i < left.length && j < right.length){
            if( left[i] <= right[j]){
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        if( i < left.length){
            result[k++] = left[i++];
        }

        if( j < right.length){
            result[k++] = right[j++];
        }
        return result;
    }
}
