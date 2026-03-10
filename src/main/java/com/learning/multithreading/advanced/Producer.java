package com.learning.multithreading.advanced;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable{

    private String name;
    private Queue<Object> store;
    private Semaphore producerSemaphore;
    private Semaphore consumerSemaphore;

    public Producer(String name,
                    Queue<Object> store,
                    Semaphore producerSemaphore,
                    Semaphore consumerSemaphore) {
        this.name = name;
        this.store = store;
        this.producerSemaphore = producerSemaphore;
        this.consumerSemaphore = consumerSemaphore;
    }

    @Override
    public void run() {
        while(true) {
            try {
                producerSemaphore.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            store.add(new Object());
            System.out.println("Produced by: " + name + ", Store size: " + store.size());
            consumerSemaphore.release();
        }
    }
}
