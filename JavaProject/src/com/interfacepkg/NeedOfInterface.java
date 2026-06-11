package com.interfacepkg;
abstract class Computer{
    abstract public void code();
}
class Laptop extends Computer{
    public void code(){
        System.out.println("code, compile, run ,....");
    }
}
class Desktop extends Computer{
    public void code(){
        System.out.println("code, compile, run the desktop works faster....");
    }
}
class Developer{
    public void devApp(Computer computerType){
        computerType.code();
    }
}
public class NeedOfInterface {
    public static void main(String[] args) {
        Computer lapii = new Laptop();
        Computer des = new Desktop();
        Developer dev = new Developer();
        dev.devApp(des);
    }
}
