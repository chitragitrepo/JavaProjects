package com.collectionpkg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class StreamAndParallelStreamSample {
    public static void main(String[] args) {

        int size = 10_000;
        List<Integer> nums = new ArrayList<>(size);

        Random ran = new Random();// this Random class will create some random values without us generating or giving any values

        for (int i = 1; i< size; i++){
            nums.add(ran.nextInt(100));// 100 is the limit or range of number that get genearted
        }
        //System.out.println(nums);

        long streamStart = System.currentTimeMillis();
        int sum1 = nums.stream()
                            .map(n -> n*2)
                            .reduce(0, (c,e)->c+e);
        long streamEnd  = System.currentTimeMillis();// this gives the time
        /// we can get the sum of the numbers like this also by MaptoInt we have a direct method


        long streamStart2  = System.currentTimeMillis();
        int sum2 = nums.stream()
                        .map(n -> {
                            try {
                                Thread.sleep(1);
                            }catch (Exception e){
                            }
                            return n*2;
                        })
                        .mapToInt(i -> i)  //  here getting the value from map and giving the same to sum method
                        .sum();
        long streamEnd2  = System.currentTimeMillis();

        long parallelStart = System.currentTimeMillis();
// parallel streams works fast but they also have to create threadsss

        // we can add delays to the stream using try catch
        int sum3 = nums.parallelStream()
                                .map(n->n*2)
                                .mapToInt(i -> i)
                                .sum();

        long parallelEnd = System.currentTimeMillis();

        long parallel2Start = System.currentTimeMillis();
        int sum4 = nums.parallelStream()
                .map(n -> {
                    try {
                        Thread.sleep(1);
                    }catch (Exception e){
                    }
                    return n*2;
                }).mapToInt(i->i).sum();
        long parallel2End = System.currentTimeMillis();

        System.out.println("sum1 sequential : " +sum1 + " time : " + (streamEnd - streamStart));
        System.out.println("sum2 : giving the time gap or wait " +sum2 + " time : " + (streamEnd2 - streamStart2));
        System.out.println("sum3  parallel: " +sum3 + " time : "+ (parallelEnd - parallelStart));
        System.out.println("sum4  parallel giving the time gap or wait: " +sum4 + " time : "+ (parallel2End - parallel2Start));
    }
}
