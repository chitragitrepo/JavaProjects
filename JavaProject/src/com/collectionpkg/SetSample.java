package com.collectionpkg;

import com.mypackageB.Person;

import java.util.HashSet;

public class SetSample {
    public static void main(String[] args) {
        HashSet<String> mySet = new HashSet<>();
        mySet.add("banana");
        mySet.add("apple");
        mySet.add("orange");
        mySet.add("grape");
        mySet.add("orange");
        System.out.println(mySet.size()  );
//        for(String fruits : mySet){
//            System.out.println(fruits);
//        }
        HashSet<String> newSet = new HashSet<>(mySet);
        newSet.add("WaterMelon");
        for(String fruits : newSet){
            System.out.println(fruits);
        }

        HashSet<Person> myPSet = new HashSet<>();
        myPSet.add(new Person("chitra", "female", 23));
        myPSet.add(new Person("chitra", "female", 23));
        myPSet.add(new Person("ruchi", "female",23));
        myPSet.add(new Person("sai", "male",21));
        for(Person p : myPSet){
            System.out.println(p.getName());
        }
    }
}
