package com.innerclasspkg;

abstract class A2{
    abstract public void show();// so this show method is abstract method so if we want to implemet this method we use inheritance like below
    abstract public void age();// we can create one more anonymous inner class in the main class
}

class B2 extends A2{// so without not dng this and condition is if that abstract method if is only called once or not more times

    public void show() {
        System.out.println("In B2 class show methods....");
    }

    public void age() {

    }
}

public class AbstractAnonymousInnerClass {
    public static void main(String[] args) {
        A2 obj = new A2()// we can create a anonymous inner class
        {
            public void show(){
                System.out.println("In anonymous inner class Show method....");
            }

            public void age(){
                System.out.println("In anonymous inner class Age method...");
            }
        };
        obj.show();
        obj.age();
    }
}
