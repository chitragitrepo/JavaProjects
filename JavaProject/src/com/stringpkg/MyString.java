package com.stringpkg;

import java.util.Locale;

public class MyString {
    public static void main(String[] args) {
        String s1 = new String("Chitra");
        String s2 = new String("Chitra");
        String s3 = "Chitra";
        String s4 = "Chitra";
        if(s3==s4){
            System.out.println("both references are pointing to same object");
        }else{
            System.out.println("pointing to different object in the heap");
        }

        String a = "Welcome";
        String b = a.concat("java");;
        System.out.println(a);
        System.out.println(b);

        String a1 = "WelCome to Python";

        String a2 = "   Hiii     World     ";
        System.out.println(a1.replace(" ", "-"));
        System.out.println(a1.substring(0,6));
        System.out.println(a1.toLowerCase(Locale.ROOT));
        System.out.println(a1.toUpperCase(Locale.ROOT));
        System.out.println(a2.trim());// remove the extra spaces in the beginning and end of the given sentence or word

        String c = new String("hii").intern();// first it creates the memory in the heap or string contants pool
        String d = new String("hii").intern();// 2nd string also have the same contant as 1st string so this intern methed will refer to the memory created for the 1st String which save time and cost
        if(c == d) {
            System.out.println("same");// this intern() method
        }else{
            System.out.println("not same");
        }// String builder and String buffer class are not immutable that means we can change the value of the string
    }
}
