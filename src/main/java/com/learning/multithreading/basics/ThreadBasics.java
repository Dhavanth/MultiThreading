package com.learning.multithreading.basics;

public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {

//        Thread thread1 = new Thread(() -> System.out.println("Thread1 is running"));
//        thread1.start();
//        System.out.println("Thread name: " + thread1.getName());
//        System.out.println("Thread ID: " + thread1.getId());
//        System.out.println("Thread State: " + thread1.getState());
//        System.out.println("Is Thread Alive: " + thread1.isAlive());
//        System.out.println("Thread Priority: " + thread1.getPriority());

        long startTime1 = System.currentTimeMillis();
        long result = 0L;
        for (long i = 0; i <= Integer.MAX_VALUE; i++) {
            result += Math.sqrt(i);
        }
        System.out.println("Sum: " + result);
        long endTime1 = System.currentTimeMillis();
        System.out.println("Execution Time: " + (endTime1 - startTime1) + " ms");

        // Thread approach

        SumThread t1 = new SumThread(0, (Integer.MAX_VALUE/2) - 1);
        SumThread t2 = new SumThread(Integer.MAX_VALUE/2, Integer.MAX_VALUE);

        long startTime = System.currentTimeMillis();
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        long totalSum = t1.getResult() + t2.getResult();
        System.out.println("Sum with Threads: " + totalSum);
        long endTime = System.currentTimeMillis();
        System.out.println("Execution Time with Threads: " + (endTime - startTime) + " ms");
    }
}
