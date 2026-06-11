package com.serializationpkg;

import java.io.Serializable;

public class Vehicle implements Serializable {
    /*to make the vehicle class serializable we need to implement the java.io.serializable interface in vehicle class*/
     transient String brand; // they are marked to default values while serialization process
    String model;
    int year;
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

}
