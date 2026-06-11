package com.serializationpkg;
import java.io.*;
public class SerializationSample {
    /*
    *  serialization is used for tranferring the java methods or classes from one network to another network
    *  network1 (java code) ---> !!!! --- >  byte or bits code ---> (java code) network2
    * converting java code or java objects  to bit code is called serialization
    * conevrting the byte streams in to java objects is called deserialization
    * this byte streams are stored in memory or database */

    public static void main(String[] args) {
    Vehicle pulsar = new Vehicle("Pulsar", "NS160", 2023);
    // ObjectOutputStream class s used for serialization
        try {
            FileOutputStream fileOutputStream = new FileOutputStream("pulsar.ser" );
            ObjectOutputStream out = new ObjectOutputStream(fileOutputStream);
            out.writeObject(pulsar);
            out.close();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Serialized data is saved in pulsar.ser file ");
        // this pulsar.ser file is created in the Project explorer pls check
        // next we will deserialize the data by using the pulsar.ser file

    }
}
