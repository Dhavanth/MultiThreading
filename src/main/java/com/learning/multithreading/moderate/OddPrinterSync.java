package com.learning.multithreading.moderate;

public class OddPrinterSync implements Runnable {
    private final int max;
    private final SharedCounter counter;

    public OddPrinterSync(int max, SharedCounter counter) {
        this.max = max;
        this.counter = counter;
    }

    @Override
    public void run() {
        synchronized (counter) {
            while (counter.value <= max) {
                if (counter.value % 2 != 0) {
                    System.out.println("Odd: " + counter.value);
                    System.out.println("Printed by " + Thread.currentThread().getName());
                    counter.value++;
                    counter.notifyAll();
                } else {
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
