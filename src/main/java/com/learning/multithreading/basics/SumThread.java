package com.learning.multithreading.basics;

public class SumThread extends Thread {
    private long start;
    private long end;
    private long result;

    public SumThread(long start, long end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        result = 0L;
        for (long i = start; i <= end; i++) {
            result += Math.sqrt(i);
        }
    }

    public long getResult() {
        return result;
    }
}
