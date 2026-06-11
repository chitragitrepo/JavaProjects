package com.variablepkg;

public class VariableSample {
    int x;// it will get initialized automatically
    boolean y;
    float z;
    char a;
    final int b=10;//initiliazing a final variable
    public static void main(String[] args) {
        VariableSample obj = new VariableSample();
        System.out.println("default value of int is : " +obj.x);// calling the instance variable using the obj
        System.out.println("default value of boolean is : "+obj.y);
        System.out.println("default value of float is : "+obj.z);
        System.out.println("default value of char is : "+obj.a);
        System.out.println("final variable value : "+obj.b);
        //local variable
        int local = 1;// it has to be initialized if not it gives an error try removing the value and print
        System.out.println(local);

        //typeCasting

        float f = 78.90f;
        int i = (int) f;
        System.out.println(i);

        int a = 3;

        int b = 6;

        int result = (~a & b) | (a & ~b);

        System.out.println(result);

        int x = 5;

        int y = 10;

        int z = (x++ > 5 && y-- < 10) ? x-- : y;
        System.out.println(z);
    }

}
