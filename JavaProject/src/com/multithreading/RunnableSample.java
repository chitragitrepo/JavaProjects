package com.multithreading;

class ABC implements Runnable{
    public void run(){
        for(int i=1;i<5;i++){
            System.out.println("Hii..  :) ");
            // if u want to give some wait time to the thread we can use sleep()

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) { throw new RuntimeException(e);
            }

        }
    }
}

class BCD implements Runnable{
    public void run(){
        for(int i=1;i<5;i++){
            System.out.println("Helloo ..  :) ");
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) { throw new RuntimeException(e);
            }
        }
    }
}
public class RunnableSample {
    public static void main(String[] args) {

        Runnable obj = new ABC(); // we are creating Reference of interface and object of a class
        Runnable obj1 = new BCD();

        Thread t1= new Thread(obj);//  we are creating thread obj becoz Runnable does not have start methods
                                    // I'm not sure please check so by creating the thread object and passing the runnable obj
                                    // we are starting the thread
        Thread t2 = new Thread(obj1);

        t1.start();
        t2.start();

    }
}
