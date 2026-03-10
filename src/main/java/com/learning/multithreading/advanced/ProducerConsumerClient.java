package com.learning.multithreading.advanced;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class ProducerConsumerClient {

    public static void main(String[] args) {
        Queue<Object> objectQueue = new ConcurrentLinkedQueue<>();
        Semaphore producerSemaphore = new Semaphore(4);
        Semaphore consumerSemaphore = new Semaphore(0);
        Producer producer1 = new Producer( "P1", objectQueue, producerSemaphore, consumerSemaphore);
        Producer producer2 = new Producer( "P2", objectQueue, producerSemaphore, consumerSemaphore);
        Producer producer3 = new Producer( "P3", objectQueue, producerSemaphore, consumerSemaphore);
        Producer producer4 = new Producer( "P4", objectQueue, producerSemaphore, consumerSemaphore);

        Consumer consumer1 = new Consumer("C1", objectQueue, producerSemaphore, consumerSemaphore);
        Consumer consumer2 = new Consumer("C2", objectQueue, producerSemaphore, consumerSemaphore);
        Consumer consumer3 = new Consumer("C3", objectQueue, producerSemaphore, consumerSemaphore);
        Consumer consumer4 = new Consumer("C4", objectQueue, producerSemaphore, consumerSemaphore);

        Thread t1 = new Thread(producer1);
        Thread t2 = new Thread(producer2);
        Thread t3 = new Thread(producer3);
        Thread t4 = new Thread(producer4);

        Thread t5 = new Thread(consumer1);
        Thread t6 = new Thread(consumer2);
        Thread t7 = new Thread(consumer3);
        Thread t8 = new Thread(consumer4);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();
        t8.start();

    }
}
