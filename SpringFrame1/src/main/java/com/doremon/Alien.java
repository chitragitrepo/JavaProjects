package com.doremon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.beans.ConstructorProperties;

@Component
public class Alien {

    @Value("23")// here we are assining the value to the variable age by using annotation @Value()
    private int age;
    // so here we created the Computer object as com so if we add @autowired annotation then spring will get the related object from the container
    @Autowired // --- Field Injection
   // @Qualifier("desktop") //--> here we are giving the bean name but we did not create any bean so give that name as class name with starting letter as small exapmple Desktop ->desktop , Laptop -> laptop
    // are in class we can also mention the
    private Computer com;  // we are using Computer becoz Laptop is implementing the computer Interface

//    @ConstructorProperties({"age", "lapi"})
//    public Alien(int age, Laptop lapi) {
//        System.out.println("two parameterized constructor...");
//        this.age = age;
//        this.lapi = lapi;
//    }

//    @Autowired // --> constructor injection
//    public Alien(int age, Computer com) {
//        System.out.println("Constructor injection is done... It is a parameterized constructor");
//        this.age = age;
//        this.com = com;
//    }

    public int getAge() {
        return age;
    }

//    public Laptop getLapi() {
//        return lapi;
//    }
//
//    public void setLapi(Laptop lapi) {
//        this.lapi = lapi;
//    }

    public Computer getCom() {
        return com;
    }
    @Autowired //--> Setter Innjection
    @Qualifier("laptop")
    public void setCom(Computer com) {
        this.com = com;
    }

    public void setAge(int age) {
        System.out.println("calling the setter after the object is created...");
        this.age = age;
    }


    public Alien() {
        System.out.println("Object is created...");
    }

    public void code(){
        System.out.println("Coding");
        com.compile();
    }
}
