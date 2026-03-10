package com.learning.multithreading.basics;

public class SharedResource {

    private int data;
    private boolean isEmpty = true;

    public synchronized void produce(int data) throws InterruptedException {
        while(!isEmpty) {
            // Wait until the resource is consumed which means resource is not empty
            wait();
        }

        this.data = data;
        isEmpty = false;
        System.out.println("Produced: " + data);
        // Notify the consumer that new data is available
        notify();
    }

    public synchronized void consume() throws InterruptedException {
        while(isEmpty) {
            wait();
        }

        System.out.println("Consumed: " + data);
        isEmpty = true;
        // Notify the producer that the resource has been consumed
        notify();
    }
}
