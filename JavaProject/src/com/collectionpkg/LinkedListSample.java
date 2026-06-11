package com.collectionpkg;

import javax.sound.midi.Soundbank;
import java.util.LinkedList;
import java.util.Vector;

public class LinkedListSample {
    public static void main(String[] args) {
        LinkedList<String> myLinkedList = new LinkedList<>();
        myLinkedList.add("b");
        myLinkedList.add("u");
        myLinkedList.add("d");
        myLinkedList.add("i");
        myLinkedList.addFirst("Juiii");//adds the string in the first
        myLinkedList.addLast("Juiii");// adds the string in the last
        myLinkedList.remove(); // this removes the first element in the list by default when the argument is not given

        for(String s : myLinkedList){
            System.out.println(s);
        }

        // vector is similar to ArrayList try finding the difference
        System.out.println("!!!!!!!!!!!!!!!  This is an example for vector   !!!!!!!!!!!!");
        Vector<String> myVector = new Vector<>();
        myVector.add("b");
        myVector.add("u");
        myVector.add("d");
        myVector.add("i");
        for(String s1 : myVector){
            System.out.println(s1);
        }

    }
}
