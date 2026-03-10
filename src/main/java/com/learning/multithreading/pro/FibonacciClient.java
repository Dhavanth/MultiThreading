package com.learning.multithreading.pro;

import java.util.concurrent.ForkJoinTask;

public class FibonacciClient {
    public static void main(String[] args) {
        int n = 1004;
        ForkJoinTask<Integer> fibonacciTask = new FibonacciTask(n);
        Integer result = fibonacciTask.invoke();
        System.out.println("Fibonacci of " + n + " is: " + result);

    }
}
