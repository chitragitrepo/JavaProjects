package com.doremon.javaconfig;

import com.doremon.Alien;
import com.doremon.Computer;
import com.doremon.Desktop;
import com.doremon.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;


@Configuration
@ComponentScan("com.doremon")// com.doremon becoz this package has all the class which has @Component annotation
public class AppJavaConfig {
//    @Bean
//    public Alien alien(@Autowired Computer com){
////    public Alien alien(@Qualifier("desktop") Computer com){
//        Alien obj = new Alien();
//        obj.setAge(23);
//        obj.setCom(com);
//        return obj;
//    }
//
//   // @Bean(name = {"com2","desktop1", "computer1"})
//    @Bean// we are not giving anyname becoz we gave in the below line as desktop so giving desktop in getBEan also works
//    //@Scope("prototype")
//    public Desktop desktop(){
//        return new Desktop();
//    }
//
//    @Bean
//    @Primary
//    public Laptop laptop(){
//        return new Laptop();
//    }

}
