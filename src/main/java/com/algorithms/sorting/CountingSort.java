package com.algorithms.sorting;

public class CountingSort {
    private int[] A = null;

    public CountingSort(int[] A){
        this.A = A;
    }

    public void sort(){
        int max = max();
        int[] count = new int[max+1];

        for( int num : A){
            count[num]++;
        }

        int i = 0;
        for( int j = 0 ; j < count.length ; j++){
            while(count[j] > 0){
                A[i++] = j;
                count[j]--;
            }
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
