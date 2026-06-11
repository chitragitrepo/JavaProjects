package com.collectionpkg;

import com.encapsulation.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Student{

    String stdName;
    int age;

    @Override
    public String toString() {
        return "Student{" +
                "stdName='" + stdName + '\'' +
                ", age=" + age +
                '}';
    }

    public String getStdName() {
        return stdName;
    }

    public void setStdName(String stdName) {
        this.stdName = stdName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Student(String stdName) {
        this.stdName = stdName;
    }

    public Student() {
    }
}

public class ConstructorReferenceSample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Chitra", "Pinna","Sowmya");

        List<Student> students = new ArrayList<>();

//        for(String name : names){
//            students.add(new Student(name));
//
//        }
        //students = names.stream().map(name -> new Student(name)).toList();

        students = names.stream().map(Student :: new).toList(); // constructor refernce we are using the Student(String stdName) constructor

        System.out.println(students);
    }
}
