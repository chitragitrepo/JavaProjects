package com.abstractpkg;


abstract class Car{
    public abstract void drive();// if we don't the function what to write to a particular method we use abstract keyWord so that we can use this method in its inherit class
    public void playMusic(){
        System.out.println("Playing music....");
    }
}
class KiaCar extends Car{
    public void drive(){
        System.out.println("Driving....");
    }
}
public class MyAbstractClass {
    public static void main(String[] args) {
        Car obj = new KiaCar();
        obj.drive();
        obj.playMusic();

    }
}

