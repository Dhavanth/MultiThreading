package com.learning.multithreading.pro;

import java.util.concurrent.RecursiveTask;

public class ParallelSum2DMatrixTask extends RecursiveTask<Integer> {
    // Compute sum of elements in each row in parallel and then sum up the row sums
    int[][] matrix;
    int startRow;
    int endRow;
    static final int THRESHOLD = 10; // threshold for splitting tasks

    public ParallelSum2DMatrixTask(int[][] matrix, int startRow, int endRow) {
        this.matrix = matrix;
        this.startRow = startRow;
        this.endRow = endRow;
    }

    @Override
    public Integer compute() {
        if (endRow - startRow <= THRESHOLD) {
            // Compute sum directly
            int sum = 0;
            for (int i = startRow; i < endRow; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    sum += matrix[i][j];
                }
            }
            return sum;
        }
        int midRow = startRow + (endRow - startRow) / 2;
        ParallelSum2DMatrixTask leftTask = new ParallelSum2DMatrixTask(matrix, startRow, midRow);
        ParallelSum2DMatrixTask rightTask = new ParallelSum2DMatrixTask(matrix, midRow, endRow);
        leftTask.fork();
        int rightResult = rightTask.compute();
        int leftResult = leftTask.join();
        return leftResult + rightResult;
    }
}
