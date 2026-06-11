package com.multithreading;

public class SynchronizedThreads implements Runnable{
    @Override
    public void run() { // if we add synchronized only one thread can call or execute the run method at a time run the code for understanding
        synchronized (this) {// we can synchronize like this also..
            for (int i = 0; i < 3; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Thread name is " + Thread.currentThread().getName() + " The i value is : " + i);
            }
        }
    }
    public void letsWait() {
        synchronized (this) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        System.out.println("Thread name is  "+ Thread.currentThread().getName());
        SynchronizedThreads obj = new SynchronizedThreads();
        Thread t1 = new Thread(obj);
        t1.setName("A");// setting the names for threads
//        Thread t2 = new Thread(obj);
//        t2.setName("B");
//        Thread t3 = new Thread(obj);
//        t3.setName("C");
        t1.start();  // we wil create multiple threads
        obj.letsWait();
//        t2.start();
//        t3.start();// here all the threads are calling the same run method only so we will get the same o/p for all the threads
/*
* we have threads with priority as MIN_PRIORITY = value is 1
*  NORMAL_PRIORITY value is 5
* MAX_PRIORITY value is 10 threads */
    }
}
