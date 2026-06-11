package com.p1;

import com.p2.C;

class A {
    public void sayHello(){
        System.out.println("Hello from A!!");
    }
}

public class B {
    public static void main(String[] args) {
        A a = new A();
        a.sayHello();

        C c = new C();
        c.sayHello();
    }
}
