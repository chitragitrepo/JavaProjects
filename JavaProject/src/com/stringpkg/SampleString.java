package com.stringpkg;

public class SampleString {
    public static void main(String[] args) {
        StringBuffer s1 = new StringBuffer("Hello ");
        s1.append("Java");
        System.out.println(s1); // here it will not create any reference directly it will add the new word


        StringBuilder s2 = new StringBuilder("Welcome to ");
        s2.append("Java");
        System.out.println(s2.charAt(2));
        System.out.println(s2);
    }
    // StringBuffer is thread-safe and StringBuilder is not thread safe

}
