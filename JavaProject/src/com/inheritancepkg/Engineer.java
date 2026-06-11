package com.inheritancepkg;

public class Engineer extends Human{
    public void coding(){
        System.out.println(name + "does the coding very well");
    }

    public static void main(String[] args) {
        Engineer engineer1 = new Engineer();
        engineer1.name = "chitra";
        engineer1.age = 23;
        engineer1.gender = "female";
        engineer1.walk();
        engineer1.coding();
    }

}
