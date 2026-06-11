package com.collectionpkg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ForEachSample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,3);

        // here are we are learning how to use forEach
        nums.forEach(n-> System.out.println(n));

        // here we are learning streams
        int result = nums.stream().filter(n -> n%2==0).map(n->n*2).reduce(0, (a,b) -> a+b);
        System.out.println(result);

        // we also perform sorting
        Stream<Integer> sortedValues = nums.stream().filter(n -> n%2==0).sorted();
        sortedValues.forEach(n -> System.out.println("sorted : "+n));

    }

}
