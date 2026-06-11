package com.enumpkg;

import java.util.SortedMap;

enum Status{// in java normal enum is also or this Status is also called as class and the Running, pending etc are called as objects
        Running, Pending, Failed, Success;
}

public class EnumClass {
    public static void main(String[] args) {
        int i =5;
        Status s = Status.Success;
        System.out.println(s);
        Status[] ss = Status.values();
        for(Status status : ss){
            System.out.println(status);
            System.out.println("Ordinal gives the order of it");
            System.out.println(status.ordinal());
        }
        //System.out.println(ss);

    }
}
