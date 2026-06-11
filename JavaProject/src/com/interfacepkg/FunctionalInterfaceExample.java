package com.interfacepkg;
@FunctionalInterface
interface A2{
    void show();
}
@FunctionalInterface
interface B2{
    void age(int i);
}
@FunctionalInterface
interface Add{
    int sum(int i, int j);
}

public class FunctionalInterfaceExample {
    public static void main(String[] args) {

        A2 functional = new A2(){
// anonymous inner class
            @Override
            public void show() {
                System.out.println("in show method...");
            }
        };
        functional.show();

        // here we are using the lambda expression to simply the code
        // we do the same process of caling the method and
        A2 obj = () -> System.out.println("in show");
        obj.show();

        B2 obj1 = (i) -> System.out.println("in show "+ i);
        obj1.age(5);

        Add obj2 = (i,j) -> i+j; // there is no need of return statement it will directly gives the output

        int sum = obj2.sum(4,5);
        System.out.println("Sum of two numbers is : "+sum);



    }
}
