package com.collectionpkg;
import java.util.*;


public class CollectionSampleArray {
    public static void main(String[] args) {
        Collection<Integer> num1 = new ArrayList<Integer>();// using collectio we cannot get the index value so we can use List<>

        List<Integer> num = new ArrayList<Integer>();

        num.add(9);
        num.add(10);
        num.add(1);
        num.add(23);
        num.add(34);

        for(int n : num){
            System.out.println(n);
        }
        System.out.println("the index value :"+num.get(3));


        Set<Integer> set = new HashSet<Integer>();// hashSet does not give the sorted values
        // set is a collection of unique values it does not allow duplicate values
        // set  is unordered --> execute the code and see
        set.add(89);
        set.add(78);
        set.add(23);
        set.add(45);
        set.add(76);
        System.out.println(set + "----> this is the HAstSet<>");

        Set<Integer> setTree = new TreeSet<Integer>();

        setTree.add(67);
        setTree.add(32);
        setTree.add(12);
        setTree.add(90);
        setTree.add(5);

        //we can also use iterartor to get the values instead of for loop
        Iterator<Integer> iterator = setTree.iterator();
        System.out.println("--> iterator values ");
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }


        System.out.println(setTree + "---> this is the TreeSet<>");



    }
}
