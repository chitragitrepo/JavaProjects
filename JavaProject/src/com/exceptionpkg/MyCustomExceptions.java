package com.exceptionpkg;

public class MyCustomExceptions extends Exception{
    String eMessage;
     MyCustomExceptions(String eMessage) {
        this.eMessage = eMessage;
    }
}
