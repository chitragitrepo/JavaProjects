package com.encapsulation;

public class A extends Person{

    public static void main(String[] args) {
        Person a = new Person();
        a.setAge(4);
        a.setName("Chitra");
        a.sleep();
        System.out.println("printing the name by get method "+a.getName());
    }
}
