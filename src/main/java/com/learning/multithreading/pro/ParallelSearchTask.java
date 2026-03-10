package com.learning.multithreading.pro;

import java.util.concurrent.RecursiveTask;
import java.util.concurrent.atomic.AtomicBoolean;

public class ParallelSearchTask extends RecursiveTask<Integer> {
    private final int[] array;
    private final int target;
    private final int start;
    private final int end;
    private static final int THRESHOLD = 10;
    static AtomicBoolean found = new AtomicBoolean(false);

    public ParallelSearchTask(int[] array, int target, int start, int end) {
        this.array = array;
        this.target = target;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (found.get()) {
            return -1;
        }
        if (end - start <= THRESHOLD) {
            for (int i = start; i < end; i++) {
                if (array[i] == target) {
                    return i;
                }
            }
            return -1;
        } else {
            int mid = start + (end - start) / 2;
            ParallelSearchTask leftTask = new ParallelSearchTask(array, target, start, mid);
            ParallelSearchTask rightTask = new ParallelSearchTask(array, target, mid, end);

            leftTask.fork();
            int rightResult = rightTask.compute();
            int leftResult = leftTask.join();

            found = new AtomicBoolean(leftResult != -1 || rightResult != -1);

            return leftResult == -1 ? rightResult : leftResult;
        }
    }
}
