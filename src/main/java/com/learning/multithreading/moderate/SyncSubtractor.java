package com.learning.multithreading.moderate;

public class SyncSubtractor implements Runnable {
    private SynchronizedCounter count;

    public SyncSubtractor(SynchronizedCounter count) {
        this.count = count;
    }

    @Override
    public void run() {
        for(int i = 0; i < 10000; i++) {
            count.decrement();
        }
    }
}
