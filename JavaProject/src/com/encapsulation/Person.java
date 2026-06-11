package com.encapsulation;

public class Person {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    private String name;
    private int age;
    public void sleep(){
        if(age>15){
            System.out.println(name+" this person is sleeping 8hrs a day!!");
        }else {
            System.out.println(name + " this person is sleeping more than 8hrs a day!!");
        }
    }
}
