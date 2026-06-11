package com.inheritancepkg;

public class TempHuman {
    public static void main(String[] args) {
        Engineer e1 = new Engineer();
        Engineer e2 = new Engineer();
        if(e1.equals(e2)){
            System.out.println("Both are equal..");
        }else{
            System.out.println("Both are not equal...");
        }
    }
}
