package com.learning.multithreading.atmoicdatastructures;

import java.util.concurrent.atomic.LongAdder;

public class LongAdderExample {
    public static void main(String[] args) {
        LongAdder counter = new LongAdder();
        counter.increment();
        counter.increment();
        counter.add(5);
        long sum = counter.sum();
        System.out.println("Counter Value: " + sum);
    }
}
