package com.interfacepkg;

interface A{
    int age = 24;
    String place = "Hyderabad";
    void show();
    void game();
}

class B implements A{

    public void show() {
        System.out.println("In show()...");

    }
       public void game() {
           System.out.println("In game 'Chess'");
    }
}
public class InterfaceDemo {
    public static void main(String[] args) {
        A obj = new B();
        obj.game();
        obj.show();
        // for getting the varibale values we use the interface
        System.out.println(A.age);
        System.out.println(A.place);
        // but we cannot assign a new value to the variables becoz they are final and static values
        // A.age=25;--. this gives error

    }
}
