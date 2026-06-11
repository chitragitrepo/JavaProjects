package com.collectionpkg;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueSample {// it follows first in first out FIFO

    public static void main(String[] args) {
//        Queue<String> myQueue = new LinkedList<>();
//        myQueue.add("apple");
//        myQueue.add("banana");
//        myQueue.add("watermelon");
//        myQueue.add("orange");
////        myQueue.remove(); // removes the peek or head element in the queue
////        myQueue.poll();//this will also remove the the head elemnt in the queue and if there is no
//                        // head element in the queue or if the queue is empty it will return null
//                        //try commenting the myqueue.add and run myqueue.poll() method
//        System.out.println("it is the head or peek element in the queue -- "+myQueue.peek());
//
//        for(String fruit : myQueue){
//            System.out.println(fruit);
//        }

        System.out.println("\n using the priorityQueue which gives in the sorted order ");

        Queue<String> myPriorityQueue = new PriorityQueue<>();
        myPriorityQueue.add("grape");
        myPriorityQueue.add("orange");
        myPriorityQueue.add("apple");
        myPriorityQueue.add("watermelon");
        myPriorityQueue.add("banana");
        for(String fruitPriority : myPriorityQueue){
            System.out.println(fruitPriority);
        }
    }

}
