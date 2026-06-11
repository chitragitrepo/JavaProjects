package com.polymorphism;

public class Elephant extends WildAnimal{
    @Override
    public void eat() {// here we want to completly override this method so we remove super.eat()
        System.out.println("I will eat fruits and leaves");
    }

    public static void main(String[] args) {
        Elephant e = new Elephant();
        e.setMinSpeed("10 Km/hr");
        e.eat();
        e.run();
    }
}
