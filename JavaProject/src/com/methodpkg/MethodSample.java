package com.methodpkg;

public class MethodSample {
    public static void main(String[] args) {
        MethodSample method = new MethodSample();
        sayHello();// the main() is static it can only call the static methods
        method.hiMethod(); // non static method called using the object
                    // sayHello() is  static method if want to call a non static we create the obj and call
    }

    public static void sayHello(){
        System.out.println("printing the HELLO!!!!");
    }

    public void hiMethod(){
        System.out.println("Hiiiii Methoddddd");
    }
}
