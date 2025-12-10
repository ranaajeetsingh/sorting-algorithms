package com.algorithms.frequency;

import java.util.*;

public class BucketSort {
    private int[] A = null;

    public BucketSort(int[] A){
        this.A = A;
    }

    public List<Integer> sort(){
        // Step 1
        Map<Integer,Integer> freq = new HashMap<>();

        for( int num : A){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }

        // Step 2
        List<Integer>[] buckets = new List[A.length+1];

        for( int num : freq.keySet()){
            int frequency = freq.get(num);
            if(buckets[frequency] == null){
                buckets[frequency] = new LinkedList<>();
            }
            buckets[frequency].add(num);
        }

        // Step 3
        List<Integer> result = new ArrayList<>();
        for( List<Integer> list : buckets){
            if( null != list){
                result.addAll(list);
            }
        }
        return result;
    }
}
