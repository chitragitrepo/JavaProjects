package com.inheritance;

public class Demo {
    public static void main(String[] args) {
        //Calculator cal = new Calculator();
        VeryAdvCalculator obj = new VeryAdvCalculator();
        System.out.println(obj.add(10,20));
        System.out.println(obj.sub(20, 7));
        System.out.println(obj.mul(2, 3));
        System.out.println(obj.div(8,2));
        System.out.println(obj.power(5, 6));
    }
}
