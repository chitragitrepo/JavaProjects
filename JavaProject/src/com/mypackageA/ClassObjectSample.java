package com.mypackageA;

import com.mypackageB.Employee;
import com.mypackageB.Person;

public class ClassObjectSample {
    public static void main(String[] args) {

        Employee budi = new Employee(01, "Budi", "tester");//calling the constructor

        Person alex = new Person("Alex", "male",45);// first object Alex
        alex.sleep();// we are calling the agrumented constructor

        Person mia = new Person();// 2nd obj mia
        mia.age = 56;
        mia.gender = "female";
        mia.name = "Mia";
        mia.sleep();

        Person james = new Person();
        james.age = 6;
        james.gender = "male";
        james.name = "James";
        james.sleep();
    }
}

