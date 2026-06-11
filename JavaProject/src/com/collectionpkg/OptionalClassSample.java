package com.collectionpkg;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalClassSample {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Chitra", "Sowmya", "Seetha", "Doremon");

        Optional<String> nameWithLetterA = names.stream()
                            .filter(str -> str.contains("e"))
                            .findFirst();
        System.out.println(nameWithLetterA.orElse("Not Found"));

        // or
    if(!(names.isEmpty())){
    System.out.println("list is not empty");
}
        String nameWithLetter = names.stream()
                .filter(str -> str.contains("x"))
                .findFirst().orElse("Not Found");
        System.out.println(nameWithLetter);
    }
    
}
