package com.interfacepkg;

interface A1{
    void show();
    void config();
}
interface X{
    void age();
}
// we can also extend or inherit to interfaces like below
interface Y extends X{

}

class B1 implements A1,Y{// here I'm directly using interface Y brcoz it already extends X interface

    public void show() {
        System.out.println("in show from interface A1");
    }

    public void config() {
        System.out.println("In config from interface A1");
    }
    public void age() {
        System.out.println("In age from interface X");
    }
}
// important points --->
// class -- class (inheritance ) -- extends
// class -- interface -- implements
// interfaces -- interfaces --- extends (we can inherit two or more interfaces)

public class MoreInterfaceDemo {
    public static void main(String[] args) {
     A1 obj;
     obj = new B1();
     obj.config();
     obj.show();
     // for caling the methods in X interface we need to create a reference from X to B

        X obj1;
        obj1 = new B1();
        obj1.age();
    }
}
