package com.multithreading;

class Count
{
    int count;
    public synchronized void increment() {
            count++;
        //System.out.println(count);
    }
}
public class RunnableSynchronizedMethod {
    public static void main(String[] args) throws InterruptedException {

        Count obj = new Count();
        Runnable C1 = () ->
        {
            for(int i=1;i<=1000;i++){
              obj.increment();
            }
        };
        Runnable C2 = () -> {
            for(int i=1;i<=1000;i++){
                obj.increment();
            }
        };
        Thread t1 = new Thread(C1);
        Thread t2 = new Thread(C2);
        t1.start();
        t2.start();

        t1.join();// join is complusory to call multiple thread for one method
        t2.join();

        System.out.println(obj.count);
       }
}
