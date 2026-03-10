package com.learning.multithreading.pro;

import java.util.concurrent.ForkJoinTask;

public class ParallelSearchClient {

    public static void main(String[] args) {
        int[] data = {1, 5, 8, 12, 15, 19, 22, 30, 35, 40, 27, 45, 50};
        int target = 27;
        ForkJoinTask<Integer> task = new ParallelSearchTask(data, target, 0, data.length);
        Integer found = task.invoke();
        if (found != -1) {
            System.out.println("Element found at index: " + found);
        } else {
            System.out.println("Element not found");
        }

    }
}
