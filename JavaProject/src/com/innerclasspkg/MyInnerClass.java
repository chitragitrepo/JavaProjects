package com.innerclasspkg;

class A{// we cannot use static for a main class we can only use static for an inner class
    public void show(){
        System.out.println("In show...");
    }

    // creating a inner class in Class "A"
    class B{
        public void play(){
            System.out.println("in play method....");
        }
    }
    static class C{
        public void age(){
            System.out.println("in age method....");
        }
    }
}
public class MyInnerClass {

    public static void main(String[] args) {

        // here we are calling the show method in the main Class "A"
        A obj = new A();
        obj.show();
        // so for calling the method play in the inner class "B" we use
        // we take the object of class A and create object for class B
        // this is for a non static class this is how we create a obj
        A.B obj1 = obj.new B();
        obj1.play();

        // for a static class like CLass "C"
        // we create obj in the following way

        A.C obj2 = new A.C();
        obj2.age();



    }
}
