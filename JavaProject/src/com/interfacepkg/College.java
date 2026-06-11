package com.interfacepkg;

public interface College {// in interface we should have the attributes that have same value for all the which implements interafce
    String Blood_color = "Red";

    public void year(int year);

    public void branch(String branch);

    default void examBranch(){
        System.out.println("this is default method which has a body for the method!!"+"\n"+"I'm from 'College' interface");
    }
}
