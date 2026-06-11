package com.interfacepkg;

public interface CollegeTemp {
    default void examBranch(){
        System.out.println("this is default method which has a body for the method!!"+"\n"+"I'm from 'CollegeTemp' interface");
    }
}
