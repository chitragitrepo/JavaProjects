package com.flowControlPkg;

import java.util.ArrayList;

public class ControlSample {
    public static void main(String[] args) {
        int a=1;
        int[] intArray = {1,3,7,9,6};
        for (int i=0;i<5;i++){
            System.out.println("Printing the for loop of i : "+i);
            System.out.println("a = " +a +" i= "+i+ " a+ i= " + (++a + i));
        }
//        for(int j=0;j<intArray.length;j++){
//            System.out.println("array List : "+intArray[j]);
//        }
        for (int i : intArray){
            System.out.println(i);
        }
    }
}
