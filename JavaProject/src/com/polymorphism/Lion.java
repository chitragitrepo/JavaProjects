package com.polymorphism;

public class Lion extends WildAnimal{
    public static void main(String[] args) {
        Lion l = new Lion();
        l.setMinSpeed("150 Km/Hr");
        l.eat();
        l.run();
    }
}
