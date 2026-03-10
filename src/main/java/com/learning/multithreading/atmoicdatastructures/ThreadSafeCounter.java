package com.learning.multithreading.atmoicdatastructures;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class ThreadSafeCounter {
    public static void main(String[] args) {
        // Implement a thread-safe hit counter using:
        // AtomicInteger and
        // LongAdder
        // Compare behavior under high contention.

        HitCounter atomicCounter = new HitCounter();
        HitCounter longAdderCounter = new HitCounter();




    }
}
