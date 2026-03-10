package com.learning.multithreading.pro;

import java.util.concurrent.RecursiveTask;

public class FibonacciTask extends RecursiveTask<Integer> {

    private final int n;
    private static final int THRESHOLD = 20;

    FibonacciTask(int n) {
        this.n = n;
    }

    @Override
    protected Integer compute() {
        if (n <= THRESHOLD) {
            return fibSequential(n);
        }

        FibonacciTask f1 = new FibonacciTask(n - 1);
        FibonacciTask f2 = new FibonacciTask(n - 2);

        f1.fork();
        int result2 = f2.compute();
        int result1 = f1.join();

        return result1 + result2;
    }

    private int fibSequential(int n) {
        if (n <= 1) return n;
        return fibSequential(n - 1) + fibSequential(n - 2);
    }
}
