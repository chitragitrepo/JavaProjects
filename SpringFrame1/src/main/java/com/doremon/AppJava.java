package com.doremon;

import com.doremon.javaconfig.AppJavaConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppJava {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppJavaConfig.class);
        // here for java based configuration so we use AnnotationConfigApplicationContext and give the class as input

        // I want the Desktop object soo
        // so similarly if we want to give name of the bean in the getBean we add the name to @Bean annotation
        // or we can give a single class name also
        // u can give multiple names in the @Bean annotation
        Desktop desktop = context.getBean("desktop",Desktop.class);
        desktop.compile();

        Alien obj1 = (Alien) context.getBean(Alien.class);
        //obj1.setAge(21);
        System.out.println("age : " + obj1.getAge());
        obj1.code();

        // for changing the scope of the from singleton where it creates the object everytime it
        //singleton --- Only one instance will be created for a single bean definition per Spring IoC container
                        // and the same object will be shared for each request made for that bean.
        //prototype --- A new instance will be created for a single bean definition every time a request is made for that bean.

        // we have @Scope annotation and we can give value to that
//        Desktop desktop1 = context.getBean("desktop",Desktop.class);
//        desktop.compile();

        // so auto wiring is a concept where for example here we have Computer which is implemented by two classes LAptop and Desktop
        // so if we want to use any method in the laptop or desktop class we need there objects
        // so we can create a single object of the computer class that can be used for accessing the methods in the both classes
        // by using autowiring

        // here we have two classes which implemt computer interface so
        // then how can the spring know from which class it has to take the method called so for that we use
        // Qualifier() annotation and gives the object name see in AppJavaConfig class
        // or u can use @Primary annotation also on the class which u ant to make as primary
        // if we use both primary ani qualifier then it takes what we gave in Qualifier

        //@Component annotation can be used on the class where we want spring frame work to create
        //objects by itself so we can add @Component annotation on Alien class Laptop class DEsktop class
        // becoz we created objects for this class in AppJavaConfig and spring.xml files soo
        // for spring to know that it has to create the objects in the AppJavaConfig class we write
        // @ComponentScan annotation and we have to add the packages name for that annotation

        // we have three types of injections
        // Field Injection, Constructor injection, Setter injection
        // Field Injection -- where we put @Autowiring to the initialization of object
        //Constructor injection -- we give @autowiring in the constructor
        // Setter injection -- we give it to the setter of the variable or object

        // to mention the scope of the class or object we can use @Scope annotation
        //@Scope(prototype) --> new instance will b created every time when the object is called
        //@Scope(singleton) --> we dont need to mention mostly it is given automatically


        // for assigning the values to the variables we have a annotation called @Value() in which we can give the value to that particular variable

    }

}
