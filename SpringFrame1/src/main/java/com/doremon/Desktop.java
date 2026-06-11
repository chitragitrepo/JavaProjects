package com.doremon;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Primary
@Scope("prototype") // after running the code u can see the value of age is 0 so a new instance is been created
public class Desktop implements Computer{

    public Desktop() {
        System.out.println("desktop object created...");
    }

    @Override
    public void compile(){
        System.out.println("Compiling using desktop....");
    }
}
