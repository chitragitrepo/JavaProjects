package com.innerclasspkg;

class A1{
    public void show(){
        System.out.println("In 'A1' show method....");
    }
}
class B1 extends A1{// inheriting the class A and overridding the method show
    public void show(){
        System.out.println("In 'B1' show method.....");
    }
}
public class AnonymousInnerClass {

    public static void main(String[] args) {

        A1 obj = new A1()
        {// so from here to line 22 it is anonymous inner class without a name
            public void show(){
                System.out.println("In new anonymous inner class 'Show Method'....");
            }
        };
        obj.show();// so while calling this method it will call the new anonymous inner class method show
    }
}
