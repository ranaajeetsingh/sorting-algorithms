package com.algorithms.sorting;

import java.util.Arrays;

public class HeapSort {
    private int[] A;

    public HeapSort(int[] A){
        this.A = A;
    }

    public void sort(){
        // Step 1 : Create Heap

        int[] heap = new int[A.length];

        for( int i = 0 ; i < A.length ; i++){
            heap[i] = A[i];
            adjustCreatedHeap(i,heap);
        }

//        Arrays.stream(heap).forEach(System.out::println);
        // Step 2 : Delete Heap
        int low = 0;
        int high = heap.length - 1;
        while( low < high ){
            int max = heap[low];
            A[high] = max;
            heap[low] = heap[high];
            heap[high--] = -1;
            adjustDeletedHeap(low,heap);
        }

    }

    private void adjustDeletedHeap(int parentIdx, int[] heap) {
        int leftIdx = parentIdx*2 + 1;
        int rightIdx = parentIdx*2 + 2;
        int maxIdx = heap[leftIdx] > heap[rightIdx] ? leftIdx : rightIdx;
        if( heap[parentIdx] < heap[maxIdx]) {
            swap(parentIdx, maxIdx, heap);
        }
    }

    private void adjustCreatedHeap(int childIdx, int[] heap) {
        if(childIdx < 1){
            return;
        }
        int parent = (childIdx-1)/2;
        if(heap[parent] < heap[childIdx]){
            swap(parent,childIdx,heap);
        }
        adjustCreatedHeap(parent,heap);
    }

    private void swap(int idx1,int idx2, int[] arr){
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;
    }
}
