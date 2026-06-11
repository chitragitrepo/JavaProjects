package com.serializationpkg;
import java.io.*;
public class DeserializationSample {
    public static void main(String[] args) {
        Vehicle pulsar = null;
        try{
            FileInputStream fileInput = new FileInputStream("pulsar.ser");
            ObjectInputStream in = new ObjectInputStream(fileInput);
            pulsar = (Vehicle)in.readObject();
            in.close();
            fileInput.close();
        }catch (IOException e){
            e.printStackTrace();
        } catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        System.out.println("The model of the bike is :"+pulsar.model);
    }

// it has readObject method to Deserialize the data
    /*
    If a parent class implemented the serialization Interface then the child class doesn't need to implement
    Only non static data members will be Serializated during the Serialization process
    Static data members and transient data members will not be seriazilzed during the serialization process
     */
}
