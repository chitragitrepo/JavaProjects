package com.inheritancepkg;

public class Doctor extends Human{

    Nurse n1 = new Nurse();
    public void surgeon(){
        System.out.println(name + " performs the surgeries ");
    }

    //overridding the speak method for Doctor's class
    public void speak(String language){

        System.out.println(name + " is a doctor who speaks in "+language+" language");
    }

    public static void main(String[] args) {
        Doctor doctor1 = new Doctor();
        doctor1.name = "chitra";
        doctor1.age = 23;
        doctor1.gender ="male";

        doctor1.speak("korean");
        doctor1.surgeon();
    }
}
