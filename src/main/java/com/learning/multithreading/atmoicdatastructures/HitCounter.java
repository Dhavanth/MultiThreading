package com.learning.multithreading.atmoicdatastructures;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class HitCounter {
    AtomicInteger counter = new AtomicInteger(0);
    LongAdder adderCounter = new LongAdder();

    void incrementAtomic() {
        counter.incrementAndGet();
    }

    void incrementAdder() {
        adderCounter.increment();
    }

    int getAtomicCount() {
        return counter.get(); // returns the current value
    }

    long getAdderCount() {
        return adderCounter.sum(); // return the sum of all the partial values from internal cells
    }
}
