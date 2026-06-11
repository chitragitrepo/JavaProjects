package com.inheritancepkg;

public class Human {//human class extends the object class explicitly  and we can not give this human class as final becoz
    // if we add final to human class we cannot extends the human class
    // or adding final to any class we cannot extend that class

    String name;
    int age;
    String gender;

    public void walk(){
        System.out.println(name + " walk like this ");
    }
    public void speak(){
        System.out.println(name + " will speak like this");
    }
}
