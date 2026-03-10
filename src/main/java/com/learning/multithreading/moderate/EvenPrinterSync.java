package com.learning.multithreading.moderate;

public class EvenPrinterSync implements Runnable {
    private final int max;
    private final SharedCounter counter;

    public EvenPrinterSync(int max, SharedCounter counter) {
        this.max = max;
        this.counter = counter;
    }

    @Override
    public void run() {
        synchronized (counter){
            while(counter.value <= max) {

                if (counter.value % 2 == 0) {
                    System.out.println("Even: " + counter.value);
                    System.out.println("Printed by " + Thread.currentThread().getName());
                    counter.value++;
                    counter.notifyAll();
                }else {
                    // surrounded wait with try-catch
                    // because wait() throws InterruptedException
                    // reason being that a thread can be interrupted while it's waiting
                    // Example: if one thread is waiting for a resource
                    // and another thread interrupts it, the waiting thread
                    // should be able to handle that interruption gracefully
                    try {
                        counter.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }
    }
}
