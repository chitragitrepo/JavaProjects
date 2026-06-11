package com.polymorphism;

public class DomesticAnimal extends Animal{// over riding the methods from super class
    @Override
    public void eat() {
        System.out.println("I will drink Milk");
    }

    @Override
    public void run() {
        System.out.println("I am running at : "+getMinSpeed());
    }
}
