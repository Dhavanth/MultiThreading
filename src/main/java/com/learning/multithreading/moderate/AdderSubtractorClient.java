package com.learning.multithreading.moderate;

public class AdderSubtractorClient {
    public static void main(String[] args) throws InterruptedException {
        Count count = new Count();

        Thread adderThread = new Thread(new Adder(count), "Adder-Thread");
        Thread subtractorThread = new Thread(new Subtractor(count), "Subtractor-Thread");

        adderThread.start();
        subtractorThread.start();

        adderThread.join();
        subtractorThread.join();

        System.out.println("Final Count Value: " + count.value);
    }

    // The final count value may not be zero due to race conditions
    // when both threads access and modify the shared Count object concurrently.
    // To ensure thread safety, synchronization mechanisms should be implemented.
    // For example, using synchronized blocks or methods to control access to the count variable.
}
