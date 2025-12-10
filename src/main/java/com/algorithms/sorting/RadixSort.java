package com.algorithms.sorting;

public class RadixSort {
    private int[] A = null;

    public RadixSort(int[] A){
        this.A = A;
    }

    public void sort(){
        int n = A.length;
        int max = max();
        int[][] radixArray = new int[10][n];
        int[] count = new int[10];
        int radix = 1;

        while( max / radix > 0){
            for(int num : A){
                int digit = ( num / radix) % 10;
                radixArray[digit][count[digit]] = num;
                count[digit]++;
            }

            int k = 0;
            for( int i = 0 ; i < 10 ; i++){
                for( int j = 0 ; j < count[i] ; j++){
                    A[k++] = radixArray[i][j];
                }
                count[i] = 0;
            }

            radix *= 10;
        }
    }

    private int max(){
        int max = 0;
        for( int num : A){
            max = Math.max(num,max);
        }
        return max;
    }
}
