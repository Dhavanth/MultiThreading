package com.learning.multithreading.moderate;

public class SyncAdder implements Runnable {
    private SynchronizedCounter count;

    public SyncAdder(SynchronizedCounter count) {
        this.count = count;
    }

    @Override
    public void run() {
        for(int i = 0; i < 10000; i++) {
            count.increment();
        }
    }
}
