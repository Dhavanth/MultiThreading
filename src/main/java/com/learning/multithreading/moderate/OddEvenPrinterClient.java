package com.learning.multithreading.moderate;

public class OddEvenPrinterClient {
    public static void main(String[] args) {
        SharedCounter counter = new SharedCounter();
        OddPrinterSync oddPrinter = new OddPrinterSync( 100, counter);
        EvenPrinterSync evenPrinter = new EvenPrinterSync(100, counter);

        Thread oddThread = new Thread(oddPrinter, "Odd-Thread");
        Thread evenThread = new Thread(evenPrinter, "Even-Thread");

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
