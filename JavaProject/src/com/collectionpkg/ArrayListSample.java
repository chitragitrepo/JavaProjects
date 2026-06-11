package com.collectionpkg;

import com.mypackageB.Person;

import java.util.ArrayList;


import java.util.Collections;

public class ArrayListSample {
    public static void main(String[] args) {
//        ArrayList myList = new ArrayList(); // if we want to store only any particular type like interger or String we give it as myList2
//        ArrayList<String> myList2 = new ArrayList<>();
//        myList.add("Apple");
//        myList.add(new Person("Alex", "male", 56));
//
//        // fectching elements from arraylist
//        //we have to cast this becoz in the index 1st position we stored a object so
//        System.out.println(((Person)myList.get(1)).getName());
//
//        // adding elements to myList2
//        myList2.add("Orange");
//        myList2.add("Apple");
//        myList2.add(1,"Banana");
//        myList2.add("Grapes");
//        //sorting the arraylist
//        Collections.sort(myList2);
//        for(String fruit : myList2){
//            System.out.println(fruit);
//        }

        ArrayList<Person> myPersonList = new ArrayList<>();
        myPersonList.add(new Person("Rama","male", 15));
        myPersonList.add(new Person("Chitra", "female", 23));
        myPersonList.add(new Person("radha", "female", 24));
        Collections.sort(myPersonList);
        for(Person p : myPersonList){
            System.out.println(p.getName());
        }

    }
}
