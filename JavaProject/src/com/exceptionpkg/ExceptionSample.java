package com.exceptionpkg;

import java.util.Scanner;

class MyException extends Exception{

    public MyException(String str) {
        super(str);
    }
}

public class ExceptionSample {
    public static void main(String[] args) throws MyException {
        int i ;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the i value : ");
        i = sc.nextInt();

        int j ;

        try{
            j=20/i;
            if(i==0){
                throw new MyException("don't use zero to divide a number...");
            }

        } catch (MyException e){
            j=18/1;
            System.out.println("that the default output " + e);
        }

        catch (Exception e) {

            j=20/1;
            System.out.println("cannot be divided by 0..");
        }
        System.out.println(j);
    }
}
