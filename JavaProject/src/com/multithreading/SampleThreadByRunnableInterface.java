package com.multithreading;

public class SampleThreadByRunnableInterface implements Runnable{
    @Override
    public synchronized void run() { // if we add synchronized only one thread can call or execute the run method at a time run the code for understanding
        for (int i =0; i<3 ; i++){
            System.out.println("Thread name is "+ Thread.currentThread().getName()+" The i value is : "+i);
        }
    }

    public static void main(String[] args) {
        SampleThreadByRunnableInterface obj = new SampleThreadByRunnableInterface();
        Thread t1 = new Thread(obj);
        t1.setName("A");// setting the names for threads
        Thread t2 = new Thread(obj);
        t2.setName("B");
        Thread t3 = new Thread(obj);
        t3.setName("C");
        t1.start();  // we wil create multiple threads
        t2.start();
        t3.start();// here all the threads are calling the same run method only so we will get the same o/p for all the threads

    }


}
