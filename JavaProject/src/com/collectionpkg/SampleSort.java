package com.collectionpkg;

import java.util.ArrayList;
import java.util.List;

public class SampleSort {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(27);
        list.add(32);
        list.add(89);
        list.add(61);
        list.add(44);  // here in the list I want to sort the elements based on the second character
                        // like 61 -- has 1 in the second place so that has to come first
                        // like 32 -- has 2 in the second place so that has to come next and soon..

        //list.sort(); /// see the comparator VS comparable video again

    }
}
