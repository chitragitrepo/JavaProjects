package com.stringpkg;

public class MyStringBuffer {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Chitra ");
        sb.capacity(); // --> gives the capacity or the space how much this stringBuffer can have it may vary sometimes
        // run the above code u will understand
        System.out.println(sb.capacity());

        sb.append("Pinna");
        System.out.println(sb);// we can append the things to the string by using stringBuffer
// explore on the method for StringBuffer -- imp



    }
}
