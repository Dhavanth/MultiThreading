package com.learning.multithreading.moderate;

public class AdderSubtractorSyncCleint {
    public static void main(String[] args) {
        SynchronizedCounter counter = new SynchronizedCounter();

        Thread adderThread = new Thread(new SyncAdder(counter));
        Thread subtractorThread = new Thread(new SyncSubtractor(counter));

        adderThread.start();
        subtractorThread.start();

        try {
            adderThread.join();
            subtractorThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Final Counter Value: " + counter.getCount());
        // The final counter value will always be zero due to synchronization
        // ensuring that increments and decrements are atomic operations.
        // This prevents race conditions when both threads access and modify
        // the shared SynchronizedCounter object concurrently.
    }
}
