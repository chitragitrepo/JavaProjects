package com.multithreading;

public class SampleThread extends Thread{
    @Override
    public void run() {
        for (int i =0; i<3 ; i++){
            System.out.println("The i value is : "+i);
        }
    }

    public static void main(String[] args) {
        SampleThread t = new SampleThread(); //if we use runnable inteface the obj " t" which we created is not a thread class obj so refere SampleThreadBYRunnableInterface class
        t.start();
    }
// we can perform multiple tasks at a time by using multi threading
    // example we can cook at the same time we can sing and can dance also..
    // each thread is assigned to perform one particular task
    // multi threading is a process of executing multiple threads simultaneaously
    // there are two ways to create threads
    /* 1. Extending the java.lang.Thread Class
    *  2. Implements the "Runnable Interface"
    *  --> we have to override the run method and implement the job*/

}
