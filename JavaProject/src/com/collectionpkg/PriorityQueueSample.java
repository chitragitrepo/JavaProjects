package com.collectionpkg;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueSample {
    public static void main(String[] args) {
        List<String> queue = new ArrayList<>();
        queue.add("Watermelon");
        queue.add("Apple");
        queue.add("Grape");
        queue.add("Apple");
        queue.add("Banana");
        queue.add("Apple");
        queue.add("Orange");
        queue.add("Apple");
        System.out.println(queue);
        queue.removeIf(testString->testString.equalsIgnoreCase("Apple"));
        System.out.println(queue);

        int a = 11;
        String result;
        result = a%2==0 ? "even" : "odd";
        System.out.println(result);
    }

}
