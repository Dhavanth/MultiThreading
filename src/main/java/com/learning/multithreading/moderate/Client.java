package com.learning.multithreading.moderate;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(9);
        // why 9 threads? because we have 9 numbers to sort
        // incase of thread size < 9, it cause ThreadPoolStarvationDeadlock
        // TPSD means that all the threads in the pool are waiting for tasks that cannot be executed
        // because there are no free threads to execute them.
        // This situation can lead to a deadlock, where the tasks are waiting indefinitely for resources that are unavailable.
        // why 9 is chosen as thread pool size here, though size of arr is 10?
        // because in Merge Sort, we keep dividing the array into two halves until we reach individual elements.
        // 10 -> [5,4] -> [2,3] & [2,2] -> [1,1] & [1,2]; [1,1] & [1,1] -> [1], [1], [1], [1], [1], [1], [1], [1], [1], [1] sizes of arrays -> total 9 splits
        // due t get() method, we are waiting for the result of the task to be available before proceeding to the next step.
        // If the thread pool size is less than the number of tasks being submitted, it can lead to a situation where all threads are busy executing tasks and waiting for results, causing a deadlock.
        // solution to this problem is use fork/join framework, which is designed to handle such recursive task splitting and merging without the risk of thread starvation.
        // Designed for recursive, divide-and-conquer algorithms
        // Uses work-stealing instead of blocking
            // Each worker has a double-ended queue
            // It executes tasks LIFO
            // Idle threads steal FIFO from others
            // No blocking → max CPU utilization
        // Optimized for CPU-bound workloads
        // In real world scenario, we should use number of available processors
        List<Integer> numbers = List.of(15, 1, 100, 24, 97, -1, 76, 4, 0, 145);
        MergeSorterSingleThread mergeSorterSingleThread = new MergeSorterSingleThread(numbers);
        long startTime = System.currentTimeMillis();
        MergeSorterMultiThread mergeSorterMultiThread = new MergeSorterMultiThread(numbers, executorService);
        //executorService.submit(mergeSorterSingleThread);
        Future<List<Integer>> mergedList = executorService.submit(mergeSorterMultiThread);
        System.out.println(mergedList.get());
        long endTime = System.currentTimeMillis();
        System.out.println("Execution Time: " + (endTime - startTime) + " ms");
        System.out.println("Done");
        executorService.shutdown();
    }
}
