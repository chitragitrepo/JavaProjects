package com.collectionpkg;

import java.util.HashMap;
import java.util.Map;

public class HashMapSample {
    // this hashMap will generate a code and stores the key value pairs in the bucket or database which is in the linkedlist format
    public static void main(String[] args) {
        HashMap<String, String> myMap = new HashMap<>();
        myMap.put("IN", "India");
        myMap.put("SK", "South Korea");
        myMap.put("AU", "Australia");
        myMap.put("CN", "Canada");
        myMap.put(null, "USA");
        System.out.println("Printing the keys in the HashMap ");
        for(String keys : myMap.keySet()){
            System.out.println(keys);
        }
        System.out.println("printing the values in the HashMap ");
        for(String values : myMap.values()){
            System.out.println(values);
        }
        System.out.println("size of the map is : "+myMap.size());

        System.out.println("using the get method : "+myMap.get("IN"));

        // for getting both key and value
        for(Map.Entry<String, String> map : myMap.entrySet()){
            System.out.println(map.getKey()+ " : " +map.getValue());
        }
        //practise the LinkedHAshMAp and TReeMap and go through the concepts..
    }
}
