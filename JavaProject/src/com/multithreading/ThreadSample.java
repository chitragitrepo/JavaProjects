package com.multithreading;

class A extends Thread{
    public void run(){
        for(int i=1;i<30;i++){
            System.out.println("Hii Seeethaaa..  :) ");
            // if u want to give some wait time to the thread we can use sleep()

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) { throw new RuntimeException(e);
            }

        }
    }
}

class B extends Thread{
    public void run(){
        for(int i=1;i<30;i++){
            System.out.println("Helloo Seethaaaa..  :) ");
            try {
                Thread.sleep(5);
                long secs = System.currentTimeMillis();
            } catch (InterruptedException e) { throw new RuntimeException(e);
            }
        }
    }
}

// if u run this u may think they are running separately and giving separate results if u increase the count size run the program u can see the diff
// so when we call start() we have scheduler in the back which will run this methods parallelly

public class ThreadSample {
    public static void main(String[] args) {

        A obj = new A();
        B obj1 = new B();

        obj.setPriority(Thread.NORM_PRIORITY-1);
        System.out.println(obj.getPriority());// this gives the priority of the thread like min =1 max =10 normal = 5
        System.out.println(obj1.getPriority());

        obj.start();
        obj1.start();
    }
}
