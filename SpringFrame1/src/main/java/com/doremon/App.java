package com.doremon;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        // here we are trying with xml format
        // what ever class that we mentioned in the spring.xml or the xml which u have created for bean then it will create the object for that class

        // in the below line only the obj is getting created byt the spring framework
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");// basically here we are creating a container
        Alien obj1 = (Alien) context.getBean("alien");
        //obj1.setAge(21);
        System.out.println("age : " + obj1.getAge());// so we are giving some value to the variable that we create so it is printing the value
        obj1.code();

//        Alien obj2 = (Alien) context.getBean("alien");
//        obj2.code();
//        System.out.println("age :  " + obj2.getAge());// the same variable here as we used prototype
                                                    // it is creating the object newly and we did not give any value to the age so it is giving us as zero

        // we have a concept of scope where it tells or gives the info about how many times the object is created
        // singleton --> only object is created and used for all whenever it is called
        // prototype --> it creates different object everytime it is called soo
        // we give this scope in the xml which we created example spring.xml where we created the beans


        // we can assign the values to the variables in xml file by using property
        // we can assign value by two types
        // like 1. setter injection --> by using setter of the variable and giving value in the xml with help of property --> value and ref
        // 2. constructor injection --> directly giving value with the help of constructor by creating aa construction with an argument in the class object
                                //--> if it has two parameter like Alien(int age, Laptop lapi) then we can use another constructor ref for that  --> value is used for datatypes and ref is used for objects
                    // if we mistakenly exchanged  the constrcutor aguments in the xml file it will throw error so we can also mention the "type" so that if we given the parameters in diff order they can get the value
                    // or simply the flow goes with the type of datatype or object so if we mention the type in constructor agrument then it searches by type
                    // we can also give index numbers

    }
}
