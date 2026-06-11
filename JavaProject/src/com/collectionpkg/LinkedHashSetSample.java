package com.collectionpkg;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class LinkedHashSetSample {// normal hashset will not give in the inserted order checkout the setSample class
    public static void main(String[] args) { // this linkedHashSet gives us the sorted or ordered set
        LinkedHashSet<String> myLinkedSet = new LinkedHashSet<>();
        myLinkedSet.add("apple");// as u can see in the output that the set is giving as inserted into the hashset
        myLinkedSet.add("banana");
        myLinkedSet.add("orange");
        myLinkedSet.add("grapes");
        for(String fruits : myLinkedSet){
            System.out.println(fruits);
        }

        System.out.println("------------ Checking the TreeSet which also gives the sorted or ordered set -----");
        TreeSet<String> myTreeSet = new TreeSet<>();
        myTreeSet.add("z");
        myTreeSet.add("h");
        myTreeSet.add("b");
        myTreeSet.add("g");
        for(String s : myTreeSet){
            System.out.println(s);
        }
    }
}
