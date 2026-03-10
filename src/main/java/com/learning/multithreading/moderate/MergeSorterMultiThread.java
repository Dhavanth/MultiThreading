package com.learning.multithreading.moderate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class MergeSorterMultiThread implements Callable<List<Integer>> {
    private List<Integer> numbers;
    private ExecutorService executorService;

    public MergeSorterMultiThread(List<Integer> numbers, ExecutorService executorService) {
        this.numbers = numbers;
        this.executorService = executorService;
    }

    @Override
    public List<Integer> call() throws ExecutionException, InterruptedException {
        if (numbers.size() == 1) {
            return numbers;
        }

        int mid = numbers.size() / 2;
        List<Integer> leftList = numbers.subList(0, mid);
        List<Integer> rightList = numbers.subList(mid, numbers.size());

        MergeSorterMultiThread leftSorter = new MergeSorterMultiThread(leftList, executorService);
        MergeSorterMultiThread rightSorter = new MergeSorterMultiThread(rightList, executorService);

        System.out.println("Number: " + numbers.size() + " printed by " + Thread.currentThread().getName());
        Future<List<Integer>> sortedLeft = this.executorService.submit(leftSorter);
        Future<List<Integer>> sortedRight = this.executorService.submit(rightSorter);

        List<Integer> mergedList = new ArrayList<>();

        int i = 0, j = 0;

        while (i < sortedLeft.get().size() && j < sortedRight.get().size()) {
            if(sortedLeft.get().get(i) <= sortedRight.get().get(j)) {
                mergedList.add(sortedLeft.get().get(i++));
            } else {
                mergedList.add(sortedRight.get().get(j++));
            }
        }

        while (i < sortedLeft.get().size()) {
            mergedList.add(sortedLeft.get().get(i++));
        }
        while (j < sortedRight.get().size()) {
            mergedList.add(sortedRight.get().get(j++));
        }
        return mergedList;
    }
}
