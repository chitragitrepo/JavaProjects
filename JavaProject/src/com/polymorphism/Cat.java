package com.polymorphism;

public class Cat extends DomesticAnimal{
    @Override
    public void eat() {
        super.eat();
        System.out.println("I will eat Meat alsoo..");
    }
    public String run(boolean hasDanger){// it is method overloading where we use the method from parent class add the arguments and use it
        if(hasDanger){
            System.out.println("I am running at 45Km/hr");
        }else{
            super.run();
        }
        return "running";
    }
    public static void main(String[] args) {
        Cat c = new Cat();
        c.setMinSpeed("4 Km/hr");
        c.eat();
        c.run(true);// argument list have to be changed for overloading a method
    }
}
