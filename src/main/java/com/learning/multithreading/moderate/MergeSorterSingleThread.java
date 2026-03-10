package com.learning.multithreading.moderate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class MergeSorterSingleThread implements Callable<List<Integer>> {
    List<Integer> listToSort;

    public MergeSorterSingleThread(List<Integer> listToSort) {
        this.listToSort = listToSort;
    }

    @Override
    public List<Integer> call() {
        if (listToSort.size() == 0) {return listToSort;}

        System.out.println("Number: " + listToSort.size() + " printed by " + Thread.currentThread().getName());

        int mid = listToSort.size() / 2;
        List<Integer> leftList = listToSort.subList(0, mid);
        List<Integer> rightList = listToSort.subList(mid, listToSort.size());

        MergeSorterSingleThread leftSorter = new MergeSorterSingleThread(leftList);
        MergeSorterSingleThread rightSorter = new MergeSorterSingleThread(rightList);

        List<Integer> sortedLeft = leftSorter.call();
        List<Integer> sortedRight = rightSorter.call();

        int i = 0, j = 0;

        List<Integer> mergedList = new ArrayList<>();

        while(i < sortedLeft.size() && j < sortedRight.size()) {
            if(sortedLeft.get(i) <= sortedRight.get(j)) {
                mergedList.add(sortedLeft.get(i++));
            } else {
                mergedList.add(sortedRight.get(j++));
            }
        }

        while(i < sortedLeft.size()) {
            mergedList.add(sortedLeft.get(i++));
        }
        while(j < sortedRight.size()) {
            mergedList.add(sortedRight.get(j++));
        }

        return mergedList;
    }
}
