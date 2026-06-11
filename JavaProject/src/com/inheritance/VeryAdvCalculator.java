package com.inheritance;

public class VeryAdvCalculator extends AdvancedCalculator{ // multi level becoz veryAdvCal is getting both AdvancedCal methods and Calculator class Methods

    public double power(int a, int b){
        return Math.pow(a,b);
    }
}
