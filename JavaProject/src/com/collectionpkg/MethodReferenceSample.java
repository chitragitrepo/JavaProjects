package com.collectionpkg;

import java.util.Arrays;
import java.util.List;

public class MethodReferenceSample {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Chitra", "Pinna", "Sowmya");

        List<String> upperCaseNames = names.stream()
                .map(String :: toUpperCase)// this is called method Reference we are we can write it as
                                            //map(name -> name.toUpperCase) instred we are Method reference
                .toList();
        upperCaseNames.forEach(System.out::println);// this is also method refernce
    }
}
