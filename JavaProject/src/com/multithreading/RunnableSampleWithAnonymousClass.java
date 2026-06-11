package com.multithreading;

public class RunnableSampleWithAnonymousClass {

    public static void main(String[] args) {

        Runnable C = () -> {
            for(int i=1;i<10;i++){
                System.out.println("Hiii");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) { throw new RuntimeException(e);
                }
            }
        };

        Runnable D = () -> {
            for (int i=0;i<10;i++){
                System.out.println("Heloo");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) { throw new RuntimeException(e);
                }
            }
        };
        Thread t1 = new Thread(C);
        Thread t2 = new Thread(D);
        t1.start();
        t2.start();
    }
}
