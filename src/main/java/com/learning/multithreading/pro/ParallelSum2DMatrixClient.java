package com.learning.multithreading.pro;

import java.util.concurrent.ForkJoinTask;

public class ParallelSum2DMatrixClient {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10}};
        ParallelSum2DMatrixTask task = new ParallelSum2DMatrixTask(matrix, 0, matrix.length);
        int totalSum = task.compute();
        System.out.println("Total Sum: " + totalSum);

        ForkJoinTask<Integer> forkJoinTask = new ParallelSum2DMatrixTask(matrix, 0, matrix.length);
        Integer sum = forkJoinTask.invoke();
        System.out.println("Total Sum using ForkJoinTask: " + sum);
    }
}
