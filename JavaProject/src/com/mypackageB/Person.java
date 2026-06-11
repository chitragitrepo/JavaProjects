package com.mypackageB;

public class Person implements Comparable<Person>{// we created a class com.mypackageA.Person and we create an object for the com.mypackageA.Person class in main class
    public String name;
    public String gender;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int age;

    public Person(){//default constructor

    }
    public Person(String name, String gender, int age){//constructor with agruments
        this.age=age;
        this.name=name;
        this.gender=gender;
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Person && this.name.equals(((Person) obj).name);
    }

    public void sleep(){
        if(age < 10){
            System.out.println(name + " The person will sleep for 12 hrs a day");
        }else if (age >= 10 && age <= 50){
            System.out.println(name + " this person will sleep less than 10 hrs a day");
        }else {
            System.out.println(name + "The persons will sleep avg of 10 hrs a day");
        }
    }

    @Override
    public int compareTo(Person o) {
        return name.compareTo(o.name);
    }
}
