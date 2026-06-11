package com.collectionpkg;

import java.util.HashMap;
import java.util.Map;

public class MapSample {

    public static void main(String[] args) {
        Map<String, Integer> sampleMap = new HashMap<String, Integer>();

        sampleMap.put("Chitra", 45);
        sampleMap.put("Doremon", 40);
        sampleMap.put("Seetha", 50);
        sampleMap.put("Sowmya", 35);
        sampleMap.put("Doremon", 35);

        for(String  key : sampleMap.keySet()){
            System.out.println(key + " : " + sampleMap.get(key));
        }
    }
}
