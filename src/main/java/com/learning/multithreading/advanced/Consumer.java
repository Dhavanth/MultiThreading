package com.learning.multithreading.advanced;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable {
    private String name;
    private Queue<Object> store;
    private Semaphore producerSemaphore;
    private Semaphore consumerSemaphore;

    public Consumer(String name,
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
        while (true) {
            try {
                consumerSemaphore.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Object obj = store.poll();
            System.out.println("Consumer " + name + " consumed: " + obj + ". Store size: " + store.size());
            producerSemaphore.release();
        }
    }
}
