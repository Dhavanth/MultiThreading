package com.learning.multithreading.basics;

public class NotifyExample {

    public static void main(String[] args) throws InterruptedException {
        SharedResource sharedResource = new SharedResource();

        Thread thread1 = new Thread(
                () -> {
                    for(int i = 1; i <= 5; i++) {
                        try {
                            sharedResource.produce(i);
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
        );

        Thread thread2 = new Thread(
                () -> {
                    for(int i = 1; i <= 5; i++) {
                        try {
                            sharedResource.consume();
                            Thread.sleep(1500);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
        );

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();


        System.out.println("Main thread is finished");

    }





}
