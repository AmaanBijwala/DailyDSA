package Amaan;

import java.lang.Thread;

public class RunnableClass{
  boolean sharedVariable=false;
    public synchronized void produce(){
        while (sharedVariable) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Exception " + e);
            }
        }
            System.out.println(Thread.currentThread().getName()+" Produced Item");
            sharedVariable=true;
            notify();
    }
    public synchronized void consume(){
        while (!sharedVariable) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Exception " + e);
            }
        }
            System.out.println(Thread.currentThread().getName()+" Consumed Item");
            sharedVariable=false;
            notify();

    }
}
