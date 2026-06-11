package com.enumpkg;
enum Status1{// in java normal enum is also or this Status is also called as class and the Running, pending etc are called as objects
    Running, Pending, Failed, Success;
}

// we cannot extend a enum class
// apart from extending it has all the properties of the class like creating objects, contructors, etc..

public class IfAndSwitchEnum {
    public static void main(String[] args) {

        Status s = Status.Success;

//        if(s == Status.Failed){
//            System.out.println("Try again..");
//        } else if(s == Status.Pending){
//            System.out.println("Please wait...");
//        } else if(s == Status.Running){
//            System.out.println("All Good..");
//        } else {
//            System.out.println("Done!!!");
//        }

        switch(s){
            case Failed :
                System.out.println("Try again..");
                break;
            case Pending:
                System.out.println("Please wait...");
                break;
            case Running:
                System.out.println("All Good..");
                break;
            default:
                System.out.println("Done!!!");
                break;
        }
    }
}
